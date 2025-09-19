//
// Árvore Binária - Exemplo de implementação em Java
// Copyright (C) 2023 André Kishimoto e Jean Marcos Laine (code changed in 2025)
//
// This program is free software: you can redistribute it and/or modify
// it under the terms of the GNU General Public License as published by
// the Free Software Foundation, either version 3 of the License, or
// (at your option) any later version.
//
// This program is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
// GNU General Public License for more details.
//
// You should have received a copy of the GNU General Public License
// along with this program.  If not, see <https://www.gnu.org/licenses/>.
//

package br.com.rha;

public class BTNode {

	private String data;
	private BTNode parent;
	private BTNode left;
	private BTNode right;

	public BTNode() {
		this("", null);
	}

	public BTNode(String data) {
		this(data, null);
	}

	public BTNode(String data, BTNode parent) {
		this.data = data;
		this.parent = parent;
		this.left = null;
		this.right = null;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public BTNode getParent() {
		return parent;
	}

	public void setParent(BTNode parent) {
		this.parent = parent;
	}

	public BTNode getLeft() {
		return left;
	}

	public void setLeft(BTNode left) {
		this.left = left;
		left.setParent(this);
	}

	public BTNode getRight() {
		return right;
	}

	public void setRight(BTNode right) {
		this.right = right;
		right.setParent(this);
	}

	public boolean hasLeftChild() {
		return left != null;
	}

	public boolean hasRightChild() {
		return right != null;
	}

	public boolean isRoot() {
		if (getParent() == null) {
			return true;
		} else {
			return false;
		}
	}

	public boolean isLeaf() {
		if (getLeft() == null && getRight() == null) {
			return true;
		} else {
			return false;
		}
	}

	public int getDegree(BTNode node) {
		int grau = 0;
		if (node.getLeft() != null) {
			grau++;
		}
		if (node.getRight() != null) {
			grau++;
		}
		return grau;
	}

	public int getLevel(BTNode node) {
		int teste = 0;
		if (node.getParent() == null) {
			return teste;
		} else {
			teste = getLevel(node.getParent());
			teste++;
			return teste;
		}

	}
//	
//	public node getLast()
//
//	public int getHeight() {
//		int teste = 0;
//		while(getLeft() != null && getRight() !=)
//	}

	@Override
	public String toString() {
		return "data: " + data + ", parent: " + (parent != null ? parent.getData() : "null") + ", left: "
				+ (left != null ? left.getData() : "null") + ", right: " + (right != null ? right.getData() : "null")
				+ ", isRoot(): " + isRoot() + ", isLeaf(): " + isLeaf();
		/*
		 * + ", getDegree(): " + getDegree() + ", getLevel(): " + getLevel() +
		 * ", getHeight(): " + getHeight();
		 */
	}

}
