message = input("Message: ")

utf = message.encode("utf-8")
print(utf)
print(utf.decode("utf-8"))

hexString = utf.hex()
print(hexString)
print(bytes.fromhex(hexString))

newByteArray = bytearray(message, "utf-8")
print(newByteArray)

convert = bytearray(utf)
print(convert)
print(utf[6:])

convert[0] = ord("h")
print(convert.decode("utf-8"))

