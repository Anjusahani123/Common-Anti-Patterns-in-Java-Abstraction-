package CommonAntiPatternsInJavaAbstraction;

interface FileUploader {
	    void uploadFile(String filePath); // No internal flags exposed
	}

	class S3FileUploader implements FileUploader {
	    public void uploadFile(String filePath) {
	        compressFile(filePath);
	        System.out.println("Uploading to AWS S3: " + filePath);
	    }

	    private void compressFile(String filePath) {
	        System.out.println("Compressing file before upload: " + filePath);
	    }
	}

