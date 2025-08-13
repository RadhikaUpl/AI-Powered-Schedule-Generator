import React from "react";
import { Routes,Route } from "react-router-dom";
import LandingPage from "../Component/LandingPage";
import Action from "../Component/Action";
import CreateSchedule from "../Component/CreateSchedule";
import Chatbot from "../Component/Chatbot";
function AppRoute()
{
    return(
        <>
            <Routes>
                <Route path="/" element={<LandingPage/>}/>
                <Route path="/action" element={<Action/>}/>
                <Route path="/generate" element={<CreateSchedule/>}/>
                
            </Routes>   
        </>
    )
}
export default AppRoute;