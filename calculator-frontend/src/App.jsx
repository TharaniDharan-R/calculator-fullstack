import "./App.css";
import { useState } from "react";

function App() {

  const [firstNumber, setFirstNumber] = useState("");
  const [secondNumber, setSecondNumber] = useState("");
  const [result, setResult] = useState("");
  function reset() {
    setFirstNumber("");
    setSecondNumber("");
    setResult("");
}
  async function add() {

    const response = await fetch(
        `http://localhost:8080/add?a=${firstNumber}&b=${secondNumber}`
    );

    const data = await response.text();

    setResult(data);

}
  async function sub(){
    const response = await fetch(
        `http://localhost:8080/sub?a=${firstNumber}&b=${secondNumber}`
    );

    const data = await response.text();

    setResult(data);
  }
  async function mul(){
    const response = await fetch(
        `http://localhost:8080/mul?a=${firstNumber}&b=${secondNumber}`
    );

    const data = await response.text();

    setResult(data);
  }
  async function div(){
    const response = await fetch(
        `http://localhost:8080/div?a=${firstNumber}&b=${secondNumber}`
    );

    const data = await response.text();

    setResult(data);
  }

  return (
   
    <div className="container">

  <h1>Calculator</h1>

  <label>First Number</label>

  <br />

  <input
    type="number"
    value={firstNumber}
    onChange={(event) => setFirstNumber(event.target.value)}
  />
  <br />
  <br />

  <label>Second Number</label>
  <br/>
  <input 
  type="number"
  value={secondNumber}
  onChange={(event) => setSecondNumber(event.target.value)}
  />  

  <br />
  <br/>
  <button onClick={add}>add</button> 
  <button onClick={sub}>sub</button>
  <button onClick={mul}>mul</button>
  <button onClick={div}>div </button>
  <button onClick={reset}>reset</button>  
  <br />
<br />

<h2>Result : {result}</h2>

</div>
  );
}

export default App;