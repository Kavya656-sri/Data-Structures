package graph;
import java.util.*;
public class Dijsktra_algorithm {

	
		static int[][] adjacencymatrix;
        static int numVertices;
        public  Dijsktra_algorithm(int numVertices) {
        	Dijsktra_algorithm.numVertices = numVertices;
        	adjacencymatrix = new int[numVertices][numVertices];
        }
        public static void addEdge(int src,int dest,int weight) {
        	adjacencymatrix[src][dest] = weight;
        }
        public static void dijkstra(int start) {
        	int[] dist=new int[numVertices];
        	boolean[] vist=new boolean[numVertices];
       Arrays.fill(dist,Integer.MAX_VALUE);
       dist[start]=0;
       
       
       for(int count=0;count<count-1;count++) {
    	   int mind=minDistance(dist,vist);//0
    	   vist[mind]=true;
    	   for(int v=0;v<numVertices;v++) {
    		   if(!vist[v] && adjacencymatrix[mind][v]!=0 && dist[mind]!=Integer.MAX_VALUE) {
    			   dist[v]=dist[mind]=adjacencymatrix[mind][v];
    		   }
    	   }
       }
       	print(dist,start);
        }
        public static void print(int[] dist,int start) {
        	System.out.print("sp:"+start);
        	for(int i=0;i<numVertices;i++) {
        		System.out.print(start+"-->"+i+"="+dist[i]);
        	}
        }
        public static int minDistance(int[] dis,boolean[] vist) {
        	int min=Integer.MAX_VALUE,minIndex=-1;
        	for(int v=0;v<numVertices;v++) {
        		if(!vist[v] && dis[v]<=min) {
        			min=dis[v];
        			minIndex=v;
        		}
        	}
        	return minIndex;
        }
        public static void main(String[] args) {
        	Dijsktra_algorithm d=new Dijsktra_algorithm(6);
        	addEdge(0,1,4);
        	addEdge(0,2,2);
        	addEdge(1,2,5);
        	addEdge(1,3,10);
        	addEdge(4,3,4);
        	addEdge(3,5,11);
	}

}
