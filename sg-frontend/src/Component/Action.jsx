import React from "react";
import '../App.css';
import { useNavigate } from "react-router-dom";
import Chatbot from "./Chatbot";

export default function Action()
{
    const navigate=useNavigate();
    function generateSchedule()
    {
        navigate("/Generate");
    }


    
    return(
        <>
        <div className="min-h-screen w-full flex justify-center items-center" style={{background:"linear-gradient(135deg, #667eea 0%, #764ba2 100%)"}}>
            <Chatbot/>
            <div className="bg-bubble" style={{ width: "200px", height: "200px", top: "10%", left: "5%" }}></div>
            <div className="bg-bubble" style={{ width: "150px", height: "150px", top: "60%", right: "10%", animationDelay: "2s" }}></div>
            <div className="bg-bubble" style={{ width: "100px", height: "100px", bottom: "20%", left: "15%", animationDelay: "4s" }}></div>

            <div className="min-h-auto w-[100%] mt-10 p-5 rounded-3xl md:w-[65%] md:p-20" style={{background:"linear-gradient(135deg, #ffffff 0%, #f8fafc 100%)"}}>
                <div className="">
                    <h1 className="text-center text-5xl font-bold mb-5 bg-gradient-to-br from-[#667eea] to-[#764ba2] bg-clip-text text-transparent">Welcome!</h1>
                    <p className="text-center text-gray-600">Choose an option to get started with your productivity journey</p>
                </div>
                <div className="flex flex-col  mt-15 gap-10 md:flex-row justify-around items-center">

                    <div
                    onClick={generateSchedule} 
                    className=" rounded-2xl transition delay-150 duration-300 ease-in-out hover:-translate-y-1 hover:scale-110 hover:cursor-pointer hover:shadow-lg shadow-green-300" style={{ background: "linear-gradient(135deg, #48bb78 0%, #38a169 100%)"}}>
                        <div className="text-center text-5xl p-5">📅</div>
                        <h2 className="text-center font-bold text-2xl p-4 text-white">Create Schedule</h2>
                        <p className="text-center p-5 text-white">Plan your day, set priorities, and organize your tasks with our intuitive scheduling tools.</p>
                    </div> 

                    <div className="  rounded-2xl transition delay-150 duration-300 ease-in-out hover:-translate-y-1 hover:scale-110 hover:cursor-pointer hover:shadow-lg shadow-blue-300" style={{background: "linear-gradient(135deg, #4299e1 0%, #3182ce 100%)"}}>

                        <div className="text-center text-5xl p-5">📊</div>
                        <h2 className="text-center font-bold text-2xl p-4 text-white">View Dashboard</h2>
                        <p className="text-center p-5 text-white">Get insights into your productivity, track progress, and view analytics of your completed tasks.</p>
                        
                    </div>

                </div>
            </div>

        </div>
        </>
    )
    
}