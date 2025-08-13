import { useState } from "react";

function Authentication()
{
    const[active,setIsActive]=useState(true);
    const[isLogin,setLogin]=useState(true);
    return(
        <>
            <div className="md:w-1/3 w-screen  min-h-screen flex flex-col md:justify-center md:items-center items-center mt-10">
                <div className="flex py-0.5 px-1  bg-[#f0e7e7] rounded-xl">
                    <button onClick={()=>{
                        setIsActive(true),
                        setLogin(true)
                    }
                        } className={`px-12 py-2 outline-none rounded-xl font-bold  ${active?"text-white":"text-[#666]"}`} style={{background:active?"linear-gradient(45deg, #667eea, #764ba2)":"#f0e7e7" }}>
                        Login
                    </button>
                    <button onClick={()=>{setIsActive(false),
                        setLogin(false)
                    }}  className={`px-12 outline-none py-2 text-[#666] rounded-xl font-bold ${active==false?"text-white":"text-[#666]"}`} style={{background:active==false? "linear-gradient(45deg, #667eea, #764ba2)":"#f0e7e7"}}>
                        Sign Up
                    </button>
                </div>
                <div className="mt-10">
                    <div className="flex flex-col">
                        <label>Username</label>

                        <input type="text" placeholder="Enter your username" className=" outline-none mt-2 w-72 px-2 py-2 border-[#f0e7e7] rounded-xl border-2 focus:border-[#667eea] "></input>
                    </div>
                    <div className="flex flex-col mt-5">
                        <label>Password</label>
                    <input type="password" placeholder="Enter your password" className=" outline-none mt-2 w-72 px-2 py-2 border-[#f0e7e7] rounded-xl border-2 focus:border-[#667eea]"></input>
                    </div>
                    {!isLogin && <div className="mt-5 flex flex-col">
                        <label>Confirm Password</label>
                        <input type="password" placeholder="Confirm your password"  className="outline-none mt-2 w-72 px-2 py-2 border-[#f0e7e7] rounded-xl border-2 focus:border-[#667eea]"></input>
                    </div>}
                </div>
                <div className="mt-10 px-20  py-2 rounded-xl  text-white font-bold outline-none" style={{background:"linear-gradient(45deg, #667eea, #764ba2)"}}>
                    { isLogin?<button>
                        Sign In 
                    </button>
                    :
                    <button>
                        Create Account
                    </button>}
                </div>
            </div>
        </>
    )
}
export default Authentication;