import React from "react"
import "../App.css" ;
function Introduction()
{
    return(
        <>    
                <div className=" relative overflow-hidden md:max-w-2/3 w-screen h-auto px-12 py-16 min-h-screen flex flex-col justify-center" style={{background:"linear-gradient(135deg, #667eea 0%, #764ba2 100%)"}} >

                      {/* 🎈 Floating background bubbles */}
      <div className="bg-bubble" style={{ width: "200px", height: "200px", top: "10%", left: "5%" }}></div>
      <div className="bg-bubble" style={{ width: "150px", height: "150px", top: "60%", right: "10%", animationDelay: "2s" }}></div>
      <div className="bg-bubble" style={{ width: "100px", height: "100px", bottom: "20%", left: "15%", animationDelay: "4s" }}></div>

                        <div className="flex gap-3">
                            <div className="w-12 h-12 flex justify-center items-center rounded-2xl" style={{background:'linear-gradient(45deg, #ff6b6b, #feca57)'}}>⚡</div>
                            <div className="text-white font-bold text-3xl mt-1">ScheduleAI</div>
                        </div>
                        <div className="mt-12">
                            <h1 className="text-6xl text-white font-bold">Smart Scheduling Powered by AI</h1>
                        </div>
                        <div className="mt-10 ">
                            <p className="text-white text-xl">Transform your productivity with intelligent schedule optimization. Let AI analyze your habits, priorities, and constraints to create the perfect schedule tailored just for you.</p>
                        </div>
                        <div className="mt-10 ">
                            <ul >
                            <li className="flex gap-2 text-lg text-white" >
                                <div>🧠</div>
                                AI-powered schedule optimization
                            </li>
                            <li className="flex gap-2 mt-2 text-lg text-white">
                                <div>📊</div>
                                Smart conflict resolution
                            </li>
                            <li className="flex gap-2 mt-2 text-lg text-white">
                                <div >⏰</div>
                                Real-time adjustments
                            </li>
                            <li className="flex gap-2 mt-2 text-lg text-white">
                                <div >📈</div>
                                Productivity analytics
                            </li>
                        </ul>
                        </div>
                </div>
        
        </>
    )
}
export default Introduction;