package ejercicio;

import java.util.List;

public class GestionUsuario {
	
	private List<Usuario> usuarios;
	
	public GestionUsuario(List<Usuario> usuarios) {
		super();
		this.usuarios = usuarios;
	}


	@Override
	public String toString() {
		return "GestionUsuario [usuarios=" + usuarios + "]";
	}


	public List<Usuario> getUsuarios() {
		return usuarios;
	}


	public void setUsuarios(List<Usuario> usuarios) {
		this.usuarios = usuarios;
	}


	public void validarNombre(int caracteres, int tope)throws TextoInvalidoException {
		
		if(caracteres<tope) {
			
			throw new TextoInvalidoException("El nombre debe tener como mínimo 3 caracteres");
		}	
	}
	
	
	public void calcularEdad(int edad, int minEdad)throws CalculoInvalidoException{
		
		if(edad<minEdad) {
			
			throw new CalculoInvalidoException("El usuario es menor de edad.");
		}
	}
	
	
	public void validarEmail(String email, String caracterEspecial)throws TextoInvalidoException{
		
		if(email.contains(caracterEspecial)) {
			
			System.out.println("Perfecto, email registrado");
		}else {
			
			throw new TextoInvalidoException("El email no contiene @");
		}
			
		
	}
	
	
	public void mostrarUsuarios() {
		
		for (Usuario usuario : usuarios) {
			
			System.out.println(usuario);
		}
		
	}
	

}
