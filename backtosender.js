
function calculatePay(deliveries) {

    let amount;

    if (deliveries < 50) {
        amount = 160;
    }
    else if (deliveries < 60) {
        amount = 200;
    }
    else if (deliveries < 70) {
        amount = 250;
    }
    else {
        amount = 500;
    }

    let totalPay = (deliveries * amount) + 5000;

    return totalPay;
}

console.log(calculatePay(80));
console.log(calculatePay(25));
