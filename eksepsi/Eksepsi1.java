package eksepsi;

public class Eksepsi1 {
	public static void main(String[] args) {
		try {
			int arr[] = new int[10];
			// Error terjadi di sini karena index maksimum adalah n-1 (yaitu 9)
			arr[10] = 25;			
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Terjadi eksepsi: " + e.getMessage());
		}
	}
}