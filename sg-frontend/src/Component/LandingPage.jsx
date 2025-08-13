import Authentication from "./Authentication";
import Introduction from "./Introductio";
function LandingPage()
{
    return(
        <>
        <div className="md:flex ">
             <Introduction/>
            <Authentication/>
        </div>
           
        </>
    )
}
export default LandingPage;