.class public final Lo/s0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo/q0;


# instance fields
.field public final d:I

.field public final e:I

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x100

    .line 2
    new-array v0, v0, [Lo/s0;

    iput-object v0, p0, Lo/s0;->f:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lo/s0;->d:I

    .line 4
    iput v0, p0, Lo/s0;->e:I

    return-void
.end method

.method public constructor <init>(II)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lo/s0;->f:Ljava/lang/Object;

    .line 7
    iput p1, p0, Lo/s0;->d:I

    and-int/lit8 p1, p2, 0x7

    if-nez p1, :cond_0

    const/16 p1, 0x8

    .line 8
    :cond_0
    iput p1, p0, Lo/s0;->e:I

    return-void
.end method

.method public constructor <init>(IILD2/a;)V
    .locals 0

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput p1, p0, Lo/s0;->d:I

    .line 11
    iput p2, p0, Lo/s0;->e:I

    .line 12
    check-cast p3, LE2/m;

    iput-object p3, p0, Lo/s0;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(IILo/x;)V
    .locals 2

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput p1, p0, Lo/s0;->d:I

    .line 15
    iput p2, p0, Lo/s0;->e:I

    .line 16
    new-instance v0, Lh1/m;

    .line 17
    new-instance v1, Lo/C;

    invoke-direct {v1, p1, p2, p3}, Lo/C;-><init>(IILo/x;)V

    .line 18
    invoke-direct {v0, v1}, Lh1/m;-><init>(Lo/A;)V

    iput-object v0, p0, Lo/s0;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public b()I
    .locals 1

    iget v0, p0, Lo/s0;->e:I

    return v0
.end method

.method public c()I
    .locals 1

    iget v0, p0, Lo/s0;->d:I

    return v0
.end method

.method public e(JLo/r;Lo/r;Lo/r;)Lo/r;
    .locals 7

    iget-object v0, p0, Lo/s0;->f:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lh1/m;

    move-wide v2, p1

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-virtual/range {v1 .. v6}, Lh1/m;->e(JLo/r;Lo/r;Lo/r;)Lo/r;

    move-result-object p1

    return-object p1
.end method

.method public f(JLo/r;Lo/r;Lo/r;)Lo/r;
    .locals 7

    iget-object v0, p0, Lo/s0;->f:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lh1/m;

    move-wide v2, p1

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-virtual/range {v1 .. v6}, Lh1/m;->f(JLo/r;Lo/r;Lo/r;)Lo/r;

    move-result-object p1

    return-object p1
.end method

.method public g(Lo/r;Lo/r;Lo/r;)J
    .locals 2

    invoke-virtual {p0}, Lo/s0;->b()I

    move-result p1

    invoke-virtual {p0}, Lo/s0;->c()I

    move-result p2

    add-int/2addr p2, p1

    int-to-long p1, p2

    const-wide/32 v0, 0xf4240

    mul-long/2addr p1, v0

    return-wide p1
.end method
