import './App.css'
import EmployeeComponent from './Component/EmployeeComponent'
import FooterComponent from './Component/FooterComponent'
import HeaderComponent from './Component/HeaderComponent'
import ListEmployeeComponent from './Component/ListEmployeeComponent'
import { BrowserRouter, Route, Routes } from 'react-router-dom'

function App() {
  

  return (
    <>
    <BrowserRouter>
    <HeaderComponent></HeaderComponent>
    <Routes>

      {/* //http://localhost:5173 */}
      <Route path='/' element={<ListEmployeeComponent></ListEmployeeComponent>}></Route>
      {/* //http://localhost:5173/employees */}
      <Route path='/employees' element={<ListEmployeeComponent></ListEmployeeComponent>}></Route>
      {/* //http://localhost:5173/add-employee */}
      <Route path='/add-employee' element={<EmployeeComponent></EmployeeComponent>}></Route>
      {/* //http://localhost:5173/update-employee/1 */}
      <Route path='/update-employee/:id' element={<EmployeeComponent></EmployeeComponent>}></Route>

    </Routes>
    <FooterComponent></FooterComponent>
    </BrowserRouter>
    </>
  )
}

export default App
