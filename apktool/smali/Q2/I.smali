.class public final LQ2/I;
.super LQ2/J;
.source "SourceFile"


# instance fields
.field public final f:LQ2/h;

.field public final synthetic g:LQ2/L;


# direct methods
.method public constructor <init>(LQ2/L;JLQ2/h;)V
    .locals 0

    iput-object p1, p0, LQ2/I;->g:LQ2/L;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p2, p0, LQ2/J;->d:J

    const/4 p1, -0x1

    iput p1, p0, LQ2/J;->e:I

    iput-object p4, p0, LQ2/I;->f:LQ2/h;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, LQ2/I;->f:LQ2/h;

    iget-object v1, p0, LQ2/I;->g:LQ2/L;

    invoke-virtual {v0, v1}, LQ2/h;->B(LQ2/s;)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-super {p0}, LQ2/J;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LQ2/I;->f:LQ2/h;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
