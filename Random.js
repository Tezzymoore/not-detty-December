let numbers = [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0];

let a = 1;

while (a <= 36000000) {

    let first = Math.floor(Math.random() * 6) + 1;
    let second = Math.floor(Math.random() * 6) + 1;

    let sum = first + second;

    numbers[sum] = numbers[sum] + 1;

    a++;
}

console.log("Sum    Count");

let b = 2;

while (b <= 12) {
    console.log(b, numbers[b]);
    b++;
}