import {useEffect, useState} from "react";
import axios from "axios";

export default function MainPage() {
    const [message, setMessage] = useState("")

    const sendMessage = async () => {
        axios.post("http://localhost:8080/send-email", {text: message}).then(response => window.location.reload());
    }

    return (<div>
        <h1>Send a message</h1>

        <input type={"text"} onChange={(event) => setMessage(event.target.value)}/>
        <button onClick={sendMessage}>send</button>
    </div>)
}