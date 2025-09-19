package br.com.rha;

public class Node {
	private Node pai,left,right;
	private String data;
	public Node getPai() {
		return pai;
	}
	public void setPai(Node pai) {
		this.pai = pai;
	}
	public Node getLeft() {
		return left;
	}
	public void setLeft(Node left) {
		this.left = left;
	}
	public Node getRight() {
		return right;
	}
	public void setRight(Node right) {
		this.right = right;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public Node(Node pai, String data) {
		super();
		this.pai = pai;
		this.left = null;
		this.right = null;
		this.data = data;
	}
	
	public boolean isRoot() {
		if(getPai() == null) {
			return true;
		}else {
			return false;
		}
	}
	
	public boolean isLeaf() {
		if(getLeft() == null && getRight() == null) {
			return true;
		}else {
			return false;
		}
	}
	
	public int getDegrees() {
		int grau = 0;
		if(getLeft() != null ) {
			grau++;
		}
		if(getRight() != null ) {
			grau++;
		}
		return grau;
	}
	
//	public int getNivel() {
//		String value = getData();
//		Node pai = getPai();
//		while( pai != null) {
//			pai = pai.getPai();
//		}
//		
//	}
	
	
	
}
