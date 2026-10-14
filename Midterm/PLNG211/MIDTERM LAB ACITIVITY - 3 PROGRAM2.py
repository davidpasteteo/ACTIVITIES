firstName = input("First name: ")
lastName = input("Last name: ")
fullName = firstName + " " + lastName

print("Full name:", fullName)
print(firstName[0:1])
print(lastName[0:1])

try:
    firstName[0] = "D"
except TypeError:
    print("Strings are immutable; individual characters cannot be changed directly.")

newName = "S" + firstName[1:]
print("New name:", newName)
print("Original name:", firstName)

for x in fullName:
    print(x)

len(fullName)
a = len(firstName)
b = len(firstName) + 1

print("Sliced first name:", fullName[0:a])
print("Sliced first name:", fullName[b:])

findChar = input("Enter character to search: ")
if len(findChar) != 1:
    print("Invalid input")
elif findChar in fullName:
    print("Character found at:", fullName.find(findChar))
else:
    print("No character found")
