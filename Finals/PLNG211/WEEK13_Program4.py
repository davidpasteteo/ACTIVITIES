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
        if count_items(word) == 1:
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


def read_search_key():
    while True:
        line = input("Enter the value to search for: ")
        words = split_into_words(line)
        if count_items(words) != 1:
            print("Invalid input. Please enter exactly one integer.")
            continue
        if not is_whole_number(words[0]):
            print("Invalid input: '" + words[0] + "' is not an integer. Please try again.")
            continue
        return text_to_number(words[0])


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


def search(root, key):
    if root is None:
        return None
    if key == root.value:
        return root
    if key < root.value:
        return search(root.left, key)
    return search(root.right, key)


def count_nodes(root):
    if root is None:
        return 0
    return 1 + count_nodes(root.left) + count_nodes(root.right)


def add_up_values(root):
    if root is None:
        return 0
    return root.value + add_up_values(root.left) + add_up_values(root.right)


values_to_insert = [50, 30, 70, 20, 40, 60, 80, 35, 45]
tree_root = build_bst(values_to_insert)

print("Full tree")
print("Preorder:", preorder(tree_root))
print("Inorder:", inorder(tree_root))
print("Postorder:", postorder(tree_root))

search_key = read_search_key()
found_node = search(tree_root, search_key)

if found_node is None:
    print("Value not found")
else:
    print("Subtree rooted at", search_key)
    print("Preorder:", preorder(found_node))
    print("Inorder:", inorder(found_node))
    print("Postorder:", postorder(found_node))
    print("Subtree node count:", count_nodes(found_node))
    print("Subtree sum:", add_up_values(found_node))
