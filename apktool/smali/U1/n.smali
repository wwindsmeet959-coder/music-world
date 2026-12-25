.class public final LU1/n;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LU1/o;

.field public final c:I

.field public final d:LU1/a;

.field public final e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>()V
    .locals 11

    .line 7
    sget-object v2, LU1/o;->e:LU1/o;

    .line 8
    new-instance v10, LU1/a;

    const/16 v0, 0x3c

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/high16 v4, 0x42700000    # 60.0f

    const/high16 v5, 0x42700000    # 60.0f

    const/4 v9, 0x0

    move-object v3, v10

    .line 10
    invoke-direct/range {v3 .. v9}, LU1/a;-><init>(FFLjava/util/List;IZZ)V

    .line 11
    const-string v1, "auto"

    const/16 v3, 0x3c

    const-string v5, "Auto \u00b7 detecting display"

    move-object v0, p0

    move-object v4, v10

    invoke-direct/range {v0 .. v5}, LU1/n;-><init>(Ljava/lang/String;LU1/o;ILU1/a;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LU1/o;ILU1/a;Ljava/lang/String;)V
    .locals 1

    const-string v0, "requestedMode"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "tier"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "device"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "reason"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LU1/n;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, LU1/n;->b:LU1/o;

    .line 4
    iput p3, p0, LU1/n;->c:I

    .line 5
    iput-object p4, p0, LU1/n;->d:LU1/a;

    .line 6
    iput-object p5, p0, LU1/n;->e:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LU1/n;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LU1/n;

    iget-object v1, p1, LU1/n;->a:Ljava/lang/String;

    iget-object v3, p0, LU1/n;->a:Ljava/lang/String;

    invoke-static {v3, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, LU1/n;->b:LU1/o;

    iget-object v3, p1, LU1/n;->b:LU1/o;

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget v1, p0, LU1/n;->c:I

    iget v3, p1, LU1/n;->c:I

    if-eq v1, v3, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, LU1/n;->d:LU1/a;

    iget-object v3, p1, LU1/n;->d:LU1/a;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, LU1/n;->e:Ljava/lang/String;

    iget-object p1, p1, LU1/n;->e:Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, LU1/n;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LU1/n;->b:LU1/o;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget v0, p0, LU1/n;->c:I

    invoke-static {v0, v2, v1}, Lo/j;->a(III)I

    move-result v0

    iget-object v2, p0, LU1/n;->d:LU1/a;

    invoke-virtual {v2}, LU1/a;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LU1/n;->e:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PerformanceProfile(requestedMode="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LU1/n;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", tier="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LU1/n;->b:LU1/o;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", targetRefreshRate="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LU1/n;->c:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", device="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LU1/n;->d:LU1/a;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", reason="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LU1/n;->e:Ljava/lang/String;

    const-string v2, ")"

    invoke-static {v0, v1, v2}, LB/j;->n(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
