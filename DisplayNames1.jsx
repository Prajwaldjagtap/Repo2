import React from 'react';

function DisplayNames1(){
   const arr=["java", "Python", "WP"]
     return ( 
     <div>
     <ul> 

{arr.map((a)=><li>{a}</li>)}
   </ul>
</div>
     );
}

export default DisplayNames1;