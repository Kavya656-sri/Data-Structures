package graph;

import java.util.*;

public class graphwithmatrix {

	static int[][] matrix;

	static int vertices;

	public graphwithmatrix(int vert) {

		vertices=vert;

		matrix =new int[vertices][vertices];

	}

	public static void print() {

		for(int i=0;i<vertices;i++) {

			for(int j=0;j<vertices;j++) {

				System.out.print(matrix[i][j]+" ");

			}

			System.out.println();

		}

	}

	public static void addEdge(int src,int dec) {

		matrix[src][dec]=1;

		matrix[dec][src]=1;

	}

	public static void bfs(int start) {

		boolean[]visited=new boolean[vertices];

		Queue<Integer>data=new LinkedList<>();

		visited[start]=true;

		data.add(start);

		while(!data.isEmpty()) {

			int current=data.poll();

			System.out.println(current+" ");

			for(int i=0;i<vertices;i++) {

				if(matrix[current][i]==1&&!visited[i]) {

					visited[i]=true;

					data.add(i);

				}

			}

		}

		

	}

	public static void main(String[] args) {

		graphwithmatrix g=new graphwithmatrix(5);

		addEdge(0,1);

		addEdge(0,2);

		addEdge(2,1);

		addEdge(2,3);

		addEdge(3,4);

		addEdge(4,1);

		print();

		bfs(0);

	}



}