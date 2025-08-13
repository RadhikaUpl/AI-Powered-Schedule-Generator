import { IoSettingsOutline } from "react-icons/io5";
import Chatbot from "./Chatbot";


function CreateSchedule()
{ 
    const addSubjects=()=>
    {
        const div=document.createElement("div");
        div.className="subjects";

        div.innerHTML=`
         <div class="flex mt-3 gap-3">
                            <input class="focus:border-[#667eea]  outline-none w-3/4 border-gray-300 border-2 px-3 py-3 rounded-xl" placeholder="Subject name"></input>  
                            <select class="focus:outline-none focus:border-[#667eea]  border-2 border-gray-300 rounded-xl px-3 py-3">
                                <option>High Priority</option>
                                <option>Medium Priority</option>
                                <option>Low Priority</option>
                            </select>
                            <i class="delete fa-solid fa-trash text-xl ml-4 mt-3 hover:text-red-900  text-red-600"></i>
                           
                        </div>
        `
        const addDiv=document.querySelector(".addsub");
        addDiv.appendChild(div);

        const deleteicon=div.querySelector(".delete");
        deleteicon.addEventListener("click", ()=>
        {
            div.remove();
        })
    }
    return(
        <>
        <div className="min-h-screen w-full bg-gradient-to-br from-blue-50 to-indigo-100 p-4 flex flex-col justify-center items-center">
      
            <div className="text-center ">
                <h1 className="text-4xl font-bold bg-gradient-to-br from-[#667eea] to-[#764ba2] bg-clip-text text-transparent">AI Task Scheduler</h1>
                <p className="mt-5 text-gray-500">Create personalized study schedules powered by AI</p>
            </div>
            <div className="h-auto w-5/6 bg-white px-10 py-10 rounded-xl mt-10">
                <div className="flex gap-2">
                    <IoSettingsOutline className="text-2xl mt-1 text-blue-700"/>
                    <h1 className=" font-semibold  text-xl">Schedule Configuration</h1>
                </div>
                <div className="mt-6">
                    <label>Subjects & Priorities</label>
                        <div className="addsub">
                        </div>
                        <p onClick={addSubjects} className=" cursor-pointer mt-3 text-lg bg-gradient-to-br from-[#667eea] to-[#764ba2] bg-clip-text text-transparent" >+ Add Subjects</p>
                     
                </div>
                <div className="mt-6 flex flex-col">
                    <label>Total Study Hours/Day</label>
                    <input className="focus:border-[#667eea] mt-3 outline-none w-full border-gray-300 border-2 px-3 py-3 rounded-xl" type="number" placeholder="e.g.,8"></input>
                </div>
                <div className="mt-6 flex flex-col">
                    <label>Break Duration (minutes)</label>
                    <input className="focus:border-[#667eea] mt-3 outline-none w-full border-gray-300 border-2 px-3 py-3 rounded-xl" type="number" ></input>
                </div>
                <div className="mt-6 flex flex-col">
                    <label>Session Length (minutes)</label>
                    <input className="focus:border-[#667eea] mt-3 outline-none w-full border-gray-300 border-2 px-3 py-3 rounded-xl" type="number" ></input>
                </div>
                 <div className="mt-6 flex flex-col">
                    <label>Preffered Start Time</label>
                    <input className="focus:border-[#667eea] mt-3 outline-none w-full border-gray-300 border-2 px-3 py-3 rounded-xl" type="time" ></input>
                </div>
                 <div className="flex justify-center items-center ">
                 
                <button className="text-center w-3/4  bg-gradient-to-br text-xl from-[#667eea] to-[#764ba2] px-3 rounded-xl mt-10 py-3 text-white font-bold">Generate AI Schedule</button>
                </div>
            </div>
           
        </div>
        </>
    )
}
export default CreateSchedule;