.class public final Ly/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/s;


# instance fields
.field public final a:Ly/B0;

.field public final b:I

.field public final c:LJ0/D;

.field public final d:LD2/a;


# direct methods
.method public constructor <init>(Ly/B0;ILJ0/D;LD2/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/S;->a:Ly/B0;

    iput p2, p0, Ly/S;->b:I

    iput-object p3, p0, Ly/S;->c:LJ0/D;

    iput-object p4, p0, Ly/S;->d:LD2/a;

    return-void
.end method


# virtual methods
.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 9

    invoke-static {p3, p4}, LP0/a;->g(J)I

    move-result v0

    invoke-interface {p2, v0}, Ls0/G;->i0(I)I

    move-result v0

    invoke-static {p3, p4}, LP0/a;->h(J)I

    move-result v1

    if-ge v0, v1, :cond_0

    move-wide v0, p3

    goto :goto_0

    :cond_0
    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v4, 0x0

    const v5, 0x7fffffff

    const/16 v8, 0xd

    move-wide v2, p3

    invoke-static/range {v2 .. v8}, LP0/a;->a(JIIIII)J

    move-result-wide v0

    :goto_0
    invoke-interface {p2, v0, v1}, Ls0/G;->c(J)Ls0/Q;

    move-result-object v7

    iget p2, v7, Ls0/Q;->d:I

    invoke-static {p3, p4}, LP0/a;->h(J)I

    move-result p3

    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    move-result p2

    iget p3, v7, Ls0/Q;->e:I

    new-instance p4, LJ/F;

    const/4 v4, 0x4

    move-object v2, p4

    move v3, p2

    move-object v5, p1

    move-object v6, p0

    invoke-direct/range {v2 .. v7}, LJ/F;-><init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v0, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, p2, p3, v0, p4}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Ly/S;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Ly/S;

    iget-object v1, p1, Ly/S;->a:Ly/B0;

    iget-object v3, p0, Ly/S;->a:Ly/B0;

    invoke-static {v3, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget v1, p0, Ly/S;->b:I

    iget v3, p1, Ly/S;->b:I

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Ly/S;->c:LJ0/D;

    iget-object v3, p1, Ly/S;->c:LJ0/D;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Ly/S;->d:LD2/a;

    iget-object p1, p1, Ly/S;->d:LD2/a;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Ly/S;->a:Ly/B0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget v2, p0, Ly/S;->b:I

    invoke-static {v2, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget-object v2, p0, Ly/S;->c:LJ0/D;

    invoke-virtual {v2}, LJ0/D;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Ly/S;->d:LD2/a;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "HorizontalScrollLayoutModifier(scrollerPosition="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Ly/S;->a:Ly/B0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", cursorOffset="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Ly/S;->b:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", transformedText="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ly/S;->c:LJ0/D;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", textLayoutResultProvider="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ly/S;->d:LD2/a;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
