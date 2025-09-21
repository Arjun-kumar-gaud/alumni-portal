


function ch()
{
    //alert("hii hii");
var sty=document.getElementById("tp").value;
//alert(sty);
document.getElementById("count").innerHTML=sty+" items";
var price = document.getElementById("sp").innerText;
var totalprice = price*sty;
// alert(totalprice);
document.getElementById("sp1").innerHTML=totalprice;

}