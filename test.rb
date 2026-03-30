let void entry () {
    setSpeed(150 in mm); 
    var number count = 0;
    count=9;
    square();
    loop (count == 5)
    {	
        count = count + 1;
        square();
    }
}

let void setSpeed(){
    var number a=0;
}

let void square(){
    Forward 30 in cm;
    Clock 90;
    Forward 300 in mm;
    Clock 90;
    Forward 30 in cm;
    Clock 90;
    Forward 300 in mm;
    Clock 90;
}