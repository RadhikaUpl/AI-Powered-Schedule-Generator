import React from "react";
import { useState } from "react";
import { BsChatSquareDots } from "react-icons/bs";
import { GoDotFill } from "react-icons/go";
import { IoClose } from "react-icons/io5";
import { IoSend } from "react-icons/io5";
import botapi from "../config/botapi";
function Chatbot()
{
    const[isClick,setClick]=useState(false);
    const toggle=()=>
    {
        setClick(!isClick);
    }
    return(
        <>
            <div
            onClick={()=>
            {
                toggle();
                botapi();
            }
            }
             className="cursor-pointer absolute bottom-8 right-8 px-5 py-5 rounded-full flex justify-center items-center  bg-gradient-to-br from-[#667eea] to-[#764ba2]">
                <BsChatSquareDots className="text-3xl text-white "/>
            </div>
            {/* chatbox */}
            {isClick && <div className="h-screen ">
                <div className=" h-[82%] rounded-xl w-sm absolute right-20 bottom-30">
                    <div className=" flex h-[18%] w-full  rounded-t-xl bg-gradient-to-br from-[#667eea] to-[#764ba2] px-8 py-4">
                        <div >
                            <h1 className="text-2xl text-white font-bold ">Support Chat</h1>
                            <div className=" mt-2 flex gap-1">
                                <GoDotFill className="mt-0.5 text-green-500" />
                                   <p className="text-sm text-white">Online</p>
                            </div>
                        </div>
                          <IoClose 
                          onClick={()=>setClick(false)}
                          className="cursor-pointer right-8 text-white font-bold text-xl top-6 absolute" />
                      
                    </div>
                    <div className=" h-[70%] bg-gradient-to-br from-blue-50 to-indigo-100">
                    </div>
                    <hr className="text-gray-300"/>
                    <div className=" rounded-b-xl py-2 px-2 flex gap-3 bg-gradient-to-br from-blue-50 to-indigo-100">
                        <input className=" px-2 py-3 focus:border-[#667eea] border-gray-300 border-2  focus:outline-none rounded-2xl w-4/5"  placeholder="Type your message... "></input>
                        <div className=" cursor-pointer px-3 py-3  rounded-full bg-gradient-to-br from-[#667eea] to-[#764ba2]">
                             <IoSend  className="text-2xl text-white"/>
                        </div>
                       
                    </div>
                </div>
            </div>}
          
        </>
    )
}
export default Chatbot;