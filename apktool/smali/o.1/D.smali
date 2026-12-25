.class public final Lo/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo/l;


# instance fields
.field public final a:Lo/m0;

.field public final b:I

.field public final c:J


# direct methods
.method public constructor <init>(Lo/m0;IJ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo/D;->a:Lo/m0;

    iput p2, p0, Lo/D;->b:I

    iput-wide p3, p0, Lo/D;->c:J

    return-void
.end method


# virtual methods
.method public final a(Lo/n0;)Lo/p0;
    .locals 4

    new-instance p1, Lo/r0;

    iget-object v0, p0, Lo/D;->a:Lo/m0;

    new-instance v1, Lo/s0;

    iget v2, v0, Lo/m0;->b:I

    iget-object v3, v0, Lo/m0;->c:Lo/x;

    iget v0, v0, Lo/m0;->a:I

    invoke-direct {v1, v0, v2, v3}, Lo/s0;-><init>(IILo/x;)V

    iget-wide v2, p0, Lo/D;->c:J

    iget v0, p0, Lo/D;->b:I

    invoke-direct {p1, v1, v0, v2, v3}, Lo/r0;-><init>(Lo/s0;IJ)V

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    instance-of v0, p1, Lo/D;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Lo/D;

    iget-object v0, p1, Lo/D;->a:Lo/m0;

    iget-object v2, p0, Lo/D;->a:Lo/m0;

    invoke-virtual {v0, v2}, Lo/m0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p1, Lo/D;->b:I

    iget v2, p0, Lo/D;->b:I

    if-ne v0, v2, :cond_0

    iget-wide v2, p0, Lo/D;->c:J

    iget-wide v4, p1, Lo/D;->c:J

    cmp-long p1, v4, v2

    if-nez p1, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, Lo/D;->a:Lo/m0;

    invoke-virtual {v0}, Lo/m0;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lo/D;->b:I

    invoke-static {v1}, Lo/j;->b(I)I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-wide v2, p0, Lo/D;->c:J

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method
