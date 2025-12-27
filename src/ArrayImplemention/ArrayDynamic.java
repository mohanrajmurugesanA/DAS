package ArrayImplemention;

public class ArrayDynamic {

	private static final int intialcapacity=16;
	private int []arr;
	private int size;
	private int capacity;
	
	ArrayDynamic(){
		size=0;
		arr=new int[intialcapacity];
		capacity=intialcapacity;
	}
	public void add(int val) {
		
		if(size==capacity) {
			expandArray();
		}
		arr[size++]=val;
	}
	
	
	private void expandArray() {
		capacity *=2;
		arr=java.util.Arrays.copyOf(arr, capacity);
	}
	
	public void dispayl() {
		System.out.println("The array element is:");
		for(int i=0;i<size;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
	
	public void insert(int pos,int val) {
		if(size==capacity) {
			expandArray();
		}
		for(int i=size-1;i>=pos;i--) {
			arr[i+1]=arr[i];
			arr[pos]=val;
			size++;
		}
	}
	
	public void delete(int pos) {
		
		for(int i=pos+1;i<size;i++) {
			arr[i-1]=arr[i];
		}
		if(capacity>intialcapacity && capacity>3*size) {
			shirnArray();
		}
	}
	private void shirnArray() {
		capacity /=2;
		arr=java.util.Arrays.copyOf(arr, capacity);
	}
}
