package br.com.rha;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BTNode n1 = new BTNode("Renan");
		BTNode n2 = new BTNode("Renan",n1);

		BTNode n3 = new BTNode("Renan",n2);
		BTNode n4 = new BTNode("Renan",n3);
		BTNode n5 = new BTNode("Renan",n4);
		BTNode n6 = new BTNode("Renan",n5);
		
		int teste = n6.getLevel(n6);
		System.out.println(teste);

		
		
	}

}
