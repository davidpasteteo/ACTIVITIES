class Book:
    def __init__(self, title, author, price):
        self._title = title
        self._author = author
        self._price = price

    def __str__(self):
        return f"Book: {self._title}, Author: {self._author}, Price: PHP {self._price:.2f}"


class Ebook(Book):
    def __init__(self, title, author, price, file_size):
        super().__init__(title, author, price)
        self._file_size = file_size

    def __str__(self):
        return f"{super().__str__()}, File Size: {self._file_size}MB"


class Vehicle:
    def __init__(self, brand, daily_rate):
        self._brand = brand
        self._daily_rate = daily_rate

    def calculate_rental(self, days):
        return self._daily_rate * days

    def __str__(self):
        rental_charge = self.calculate_rental(3)
        return f"Car: {self._brand}, Daily rate: PHP {self._daily_rate:.2f}, Rental Charge: PHP {rental_charge:.2f}"


class Car(Vehicle):
    def __init__(self, brand, daily_rate, seat_capacity):
        super().__init__(brand, daily_rate)
        self._seat_capacity = seat_capacity

    def __str__(self):
        return f"{super().__str__()}, Seat Capacity: {self._seat_capacity}"


class Motorcycle(Vehicle):
    def __init__(self, brand, daily_rate, engine_capacity):
        super().__init__(brand, daily_rate)
        self._engine_capacity = engine_capacity

    def __str__(self):
        return f"{super().__str__()}, Engine capacity: {self._engine_capacity} cc"


def main():
    books = [
        Book("Python Basics", "Maria Santos", 450),
        Ebook("Learning OOP", "Ana Cruz", 300, 5),
        Ebook("Java Programming", "David Pasteteo", 250, 5)
    ]

    for book in books:
        print(book)
    print("=============================================================================")

    vehicles = [Car("Toyota", 1500, 5),
                Motorcycle("Honda", 500, 150),
                Car("Mercedes", 4000, 6)
                ]
    for vehicle in vehicles:
        print(vehicle)


if __name__ == "__main__":
    main()


