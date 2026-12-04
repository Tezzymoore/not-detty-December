
def calculate_wage(delivery):

    if delivery < 50:
        amount = 160

    elif delivery < 60:
        amount = 200

    elif delivery < 70:
        amount = 250

    else:
        amount = 500

    wage = (delivery * amount) + 5000

    return wage


print(calculate_wage(80))
print(calculate_wage(25))
