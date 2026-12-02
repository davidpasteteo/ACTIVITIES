class Node:
    def __init__(self, value):
        self.value = value
        self.left = None
        self.right = None


def split_into_words(line):
    words = []
    current_word = ""
    for character in line:
        if character == " " or character == "\t":
            if current_word != "":
                words.append(current_word)
                current_word = ""
        else:
            current_word = current_word + character
    if current_word != "":
        words.append(current_word)
    return words


def count_items(items):
    total = 0
    for item in items:
        total = total + 1
    return total


def is_whole_number(word):
    digits = "0123456789"
    start_position = 0
    if word[0] == "-" or word[0] == "+":
        start_position = 1
    if start_position == 1:
        only_sign = True
        for character in word:
            if character != word[0]:
                only_sign = False
        if only_sign and count_items(word) == 1:
            return False
    position = 0
    for character in word:
        if position >= start_position:
            if character not in digits:
                return False
        position = position + 1
    return True


def text_to_number(word):
    digits = "0123456789"
    is_negative = False
    start_position = 0
    if word[0] == "-":
        is_negative = True
        start_position = 1
    elif word[0] == "+":
        start_position = 1
    number = 0
    position = 0
    for character in word:
        if position >= start_position:
            digit_value = 0
            for digit in digits:
                if digit == character:
                    break
                digit_value = digit_value + 1
            number = number * 10 + digit_value
        position = position + 1
    if is_negative:
        number = 0 - number
    return number


def read_values():
    while True:
        line = input("Enter integers separated by spaces: ")
        words = split_into_words(line)
        if count_items(words) > 100:
            print("Too many values. Please enter at most 100 numbers.")
            continue
        numbers = []
        all_valid = True
        for word in words:
            if not is_whole_number(word):
                print("Invalid input: '" + word + "' is not an integer. Please enter the whole list again.")
                all_valid = False
                break
            numbers.append(text_to_number(word))
        if all_valid:
            return numbers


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


def count_nodes(root):
    if root is None:
        return 0
    return 1 + count_nodes(root.left) + count_nodes(root.right)


def count_leaves(root):
    if root is None:
        return 0
    if root.left is None and root.right is None:
        return 1
    return count_leaves(root.left) + count_leaves(root.right)


def height(root):
    if root is None:
        return 0
    left_height = height(root.left)
    right_height = height(root.right)
    if left_height > right_height:
        return left_height + 1
    return right_height + 1


numbers_entered = read_values()
tree_root = build_bst(numbers_entered)

print("Preorder:", preorder(tree_root))
print("Inorder:", inorder(tree_root))
print("Postorder:", postorder(tree_root))
print("Unique nodes:", count_nodes(tree_root))
print("Leaf nodes:", count_leaves(tree_root))
print("Height:", height(tree_root))
