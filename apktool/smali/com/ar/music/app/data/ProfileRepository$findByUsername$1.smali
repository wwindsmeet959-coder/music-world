.class final Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;
.super Lw2/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/ProfileRepository;->findByUsername(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lw2/e;
    c = "com.ar.music.app.data.ProfileRepository"
    f = "ProfileRepository.kt"
    l = {
        0x27
    }
    m = "findByUsername"
.end annotation


# instance fields
.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/ar/music/app/data/ProfileRepository;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/ProfileRepository;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/ProfileRepository;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;->label:I

    iget-object p1, p0, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lcom/ar/music/app/data/ProfileRepository;->findByUsername(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
