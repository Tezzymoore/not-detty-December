
for (let twelveDay = 1; twelveDay <= 12; twelveDay++) {

    let dayName = "";

    switch (twelveDay) {
        case 1: dayName = "first"; break;
        case 2: dayName = "second"; break;
        case 3: dayName = "third"; break;
        case 4: dayName = "fourth"; break;
        case 5: dayName = "fifth"; break;
        case 6: dayName = "sixth"; break;
        case 7: dayName = "seventh"; break;
        case 8: dayName = "eighth"; break;
        case 9: dayName = "ninth"; break;
        case 10: dayName = "tenth"; break;
        case 11: dayName = "eleventh"; break;
        case 12: dayName = "twelfth"; break;
    }

    console.log("On the " + dayName + " day of Christmas, my true love gave to me:");

    switch (twelveDay) {
        case 12: console.log("Twelve drummers drumming");
        case 11: console.log("Eleven pipers piping");
        case 10: console.log("Ten lords a-leaping");
        case 9: console.log("Nine ladies dancing");
        case 8: console.log("Eight maids a-milking");
        case 7: console.log("Seven swans a-swimming");
        case 6: console.log("Six geese a-laying");
        case 5: console.log("Five gold rings");
        case 4: console.log("Four calling birds");
        case 3: console.log("Three French hens");
        case 2: console.log("Two turtle doves");
        case 1:
            if (twelveDay === 1) {
                console.log("A partridge in a pear tree");
            } else {
                console.log("And a partridge in a pear tree");
            }
    }

    console.log("");
}
