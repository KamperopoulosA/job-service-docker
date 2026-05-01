db = db.getSiblingDB('job');

db.createUser({
    user: "job_user",
    pwd: "job_password",
    roles:[
        {
            role: "readWrite",
            db: "job"
        }
    ]

});


db.createCollection('job');

db.products.insertMany(
    [
        {
            description:"senior java developer",
            company:"amazon",
            skills: ["java", "spring", "docker"],
            salary: 10000,
            isRemote: false



        },
        {
                 description:"senior java developer",
                        company:"google",
                        skills: ["java", "spring", "docker"],
                        salary: 10000,
                        isRemote: true


        }

    ]


)