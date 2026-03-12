async function cargarAlumnos(){

const res = await fetch("http://localhost:8080/alumnos")

const alumnos = await res.json()

const container = document.getElementById("alumnos")

container.innerHTML=""

alumnos.forEach(a=>{

container.innerHTML += `
<div class="card">
<b>${a.nombre} ${a.apellidos}</b>
<br>
Año nacimiento: ${a.anioNacimiento}
</div>
`
})

}


async function cargarCursos(){

const res = await fetch("http://localhost:8080/cursos")

const cursos = await res.json()

const container = document.getElementById("cursos")

container.innerHTML=""

cursos.forEach(c=>{

container.innerHTML += `
<div class="card">
<b>${c.nombre}</b>
<br>
Activo: ${c.activo}
</div>
`
})

}}