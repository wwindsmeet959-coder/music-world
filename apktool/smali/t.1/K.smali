.class public final Lt/K;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:I

.field public c:Ls0/G;

.field public d:Ls0/Q;

.field public e:Ls0/G;

.field public f:Ls0/Q;

.field public g:Ll/i;

.field public h:Ll/i;


# direct methods
.method public constructor <init>(II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lt/K;->a:I

    iput p2, p0, Lt/K;->b:I

    return-void
.end method


# virtual methods
.method public final a(IIZ)Ll/i;
    .locals 4

    const/4 v0, 0x2

    invoke-static {v0}, Lo/j;->b(I)I

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    const/4 v3, 0x1

    if-eq v1, v3, :cond_3

    if-eq v1, v0, :cond_2

    const/4 v0, 0x3

    if-ne v1, v0, :cond_1

    if-eqz p3, :cond_0

    iget-object v2, p0, Lt/K;->g:Ll/i;

    goto :goto_0

    :cond_0
    add-int/2addr p1, v3

    iget p3, p0, Lt/K;->a:I

    if-lt p1, p3, :cond_3

    iget p1, p0, Lt/K;->b:I

    if-lt p2, p1, :cond_3

    iget-object v2, p0, Lt/K;->h:Ll/i;

    goto :goto_0

    :cond_1
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_2
    if-eqz p3, :cond_3

    iget-object v2, p0, Lt/K;->g:Ll/i;

    :cond_3
    :goto_0
    return-object v2
.end method

.method public final b(Ls0/G;Ls0/G;J)V
    .locals 4

    const/4 v0, 0x1

    invoke-static {v0, p3, p4}, Lt/b;->d(IJ)J

    move-result-wide p3

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-static {p3, p4}, LP0/a;->g(J)I

    move-result v1

    invoke-interface {p1, v1}, Ls0/G;->f0(I)I

    move-result v1

    invoke-interface {p1, v1}, Ls0/G;->j0(I)I

    move-result v2

    invoke-static {v1, v2}, Ll/i;->a(II)J

    move-result-wide v1

    new-instance v3, Ll/i;

    invoke-direct {v3, v1, v2}, Ll/i;-><init>(J)V

    iput-object v3, p0, Lt/K;->g:Ll/i;

    iput-object p1, p0, Lt/K;->c:Ls0/G;

    iput-object v0, p0, Lt/K;->d:Ls0/Q;

    :cond_0
    if-eqz p2, :cond_1

    invoke-static {p3, p4}, LP0/a;->g(J)I

    move-result p1

    invoke-interface {p2, p1}, Ls0/G;->f0(I)I

    move-result p1

    invoke-interface {p2, p1}, Ls0/G;->j0(I)I

    move-result p3

    invoke-static {p1, p3}, Ll/i;->a(II)J

    move-result-wide p3

    new-instance p1, Ll/i;

    invoke-direct {p1, p3, p4}, Ll/i;-><init>(J)V

    iput-object p1, p0, Lt/K;->h:Ll/i;

    iput-object p2, p0, Lt/K;->e:Ls0/G;

    iput-object v0, p0, Lt/K;->f:Ls0/Q;

    :cond_1
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lt/K;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lt/K;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, p0, Lt/K;->a:I

    iget v3, p1, Lt/K;->a:I

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget v1, p0, Lt/K;->b:I

    iget p1, p1, Lt/K;->b:I

    if-eq v1, p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final hashCode()I
    .locals 3

    const/4 v0, 0x2

    invoke-static {v0}, Lo/j;->b(I)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget v2, p0, Lt/K;->a:I

    invoke-static {v2, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget v1, p0, Lt/K;->b:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "FlowLayoutOverflowState(type="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v1, "Clip"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", minLinesToShowCollapse="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lt/K;->a:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", minCrossAxisSizeToShowCollapse="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lt/K;->b:I

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, LB/j;->l(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
