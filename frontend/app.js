async function shorten(){

 const url=document.getElementById("urlInput").value;

 const res=await fetch("http://localhost:8080/api/shorten",{
  method:"POST",
  headers:{ "Content-Type":"application/json" },
  body:JSON.stringify({url:url})
 });

 const data=await res.json();

 document.getElementById("result").innerHTML =
   `<a href="${data.shortUrl}">${data.shortUrl}</a>`;
}