.class public final Lo/m0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo/z;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Lo/x;


# direct methods
.method public constructor <init>(IILo/x;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lo/m0;->a:I

    iput p2, p0, Lo/m0;->b:I

    iput-object p3, p0, Lo/m0;->c:Lo/x;

    return-void
.end method


# virtual methods
.method public final a(Lo/n0;)Lo/p0;
    .locals 3

    new-instance p1, Lo/s0;

    iget v0, p0, Lo/m0;->a:I

    iget v1, p0, Lo/m0;->b:I

    iget-object v2, p0, Lo/m0;->c:Lo/x;

    invoke-direct {p1, v0, v1, v2}, Lo/s0;-><init>(IILo/x;)V

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Lo/m0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Lo/m0;

    iget v0, p1, Lo/m0;->a:I

    iget v2, p0, Lo/m0;->a:I

    if-ne v0, v2, :cond_0

    iget v0, p1, Lo/m0;->b:I

    iget v2, p0, Lo/m0;->b:I

    if-ne v0, v2, :cond_0

    iget-object p1, p1, Lo/m0;->c:Lo/x;

    iget-object v0, p0, Lo/m0;->c:Lo/x;

    invoke-static {p1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public final hashCode()I
    .locals 2

    iget v0, p0, Lo/m0;->a:I

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lo/m0;->c:Lo/x;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget v0, p0, Lo/m0;->b:I

    add-int/2addr v1, v0

    return v1
.end method
