class Node:
    def __init__(self, value):
        self.value = value
        self.left = None
        self.right = None


def insert(root, value):
    if root is None:
        return Node(value)
    if value < root.value:
        root.left = insert(root.left, value)
    elif value > root.value:
        root.right = insert(root.right, value)
    return root


def build_bst(values):
    root = None
    for value in values:
        root = insert(root, value)
    return root


def preorder(root):
    if root is None:
        return []
    return [root.value] + preorder(root.left) + preorder(root.right)


def inorder(root):
    if root is None:
        return []
    return inorder(root.left) + [root.value] + inorder(root.right)


def postorder(root):
    if root is None:
        return []
    return postorder(root.left) + postorder(root.right) + [root.value]


def mirror_copy(root):
    if root is None:
        return None
    new_node = Node(root.value)
    new_node.left = mirror_copy(root.right)
    new_node.right = mirror_copy(root.left)
    return new_node


def reverse_list(items):
    reversed_items = []
    for item in items:
        reversed_items = [item] + reversed_items
    return reversed_items


def count_items(items):
    total = 0
    for item in items:
        total = total + 1
    return total


def lists_are_equal(first_list, second_list):
    if count_items(first_list) != count_items(second_list):
        return False
    first_position = 0
    for first_item in first_list:
        second_position = 0
        for second_item in second_list:
            if second_position == first_position and first_item != second_item:
                return False
            second_position = second_position + 1
        first_position = first_position + 1
    return True


values_to_insert = [40, 20, 60, 10, 30, 50, 70, 20]
original_root = build_bst(values_to_insert)

original_preorder_before = preorder(original_root)
original_inorder_before = inorder(original_root)
original_postorder_before = postorder(original_root)

print("Original tree")
print("Preorder:", original_preorder_before)
print("Inorder:", original_inorder_before)
print("Postorder:", original_postorder_before)

mirrored_root = mirror_copy(original_root)

mirrored_preorder = preorder(mirrored_root)
mirrored_inorder = inorder(mirrored_root)
mirrored_postorder = postorder(mirrored_root)

print("Mirrored tree")
print("Preorder:", mirrored_preorder)
print("Inorder:", mirrored_inorder)
print("Postorder:", mirrored_postorder)

inorder_is_reversed = lists_are_equal(mirrored_inorder, reverse_list(original_inorder_before))

original_is_unchanged = (
    lists_are_equal(preorder(original_root), original_preorder_before)
    and lists_are_equal(inorder(original_root), original_inorder_before)
    and lists_are_equal(postorder(original_root), original_postorder_before)
)

print("Inorder reversed:", inorder_is_reversed)
print("Original unchanged:", original_is_unchanged)
print("A mirror generally reverses the usual BST ordering.")
