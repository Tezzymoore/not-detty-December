import random

numbers = [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]

for a in range(36000000):

    first = random.randint(1, 6)
    second = random.randint(1, 6)

    sum = first + second

    numbers[sum] = numbers[sum] + 1

print("Sum    Count")

for a in range(2, 13):
    print(a, numbers[a])