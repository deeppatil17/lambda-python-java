import json
def welcome_handler(event,context):
    message='Your file is successfully uploaded!! Thanks.'
    print(message)
    return {
        'statusCode': 200,
        'body': json.dumps('Greeting from TO Python World')
    }

# Add block for local testing
if __name__=="__main__":
    #Fake AWS Lambda event and context
    sample_event={}
    sample_context={}

    response=welcome_handler(sample_event,sample_context)
    print("Response:",response)