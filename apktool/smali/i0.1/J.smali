.class public final Li0/J;
.super Li0/H;
.source "SourceFile"


# instance fields
.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/Object;

.field public final f:I

.field public final g:Lc0/p;

.field public final h:F

.field public final i:Lc0/p;

.field public final j:F

.field public final k:F

.field public final l:I

.field public final m:I

.field public final n:F

.field public final o:F

.field public final p:F

.field public final q:F


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/List;ILc0/p;FLc0/p;FFIIFFFF)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Li0/J;->d:Ljava/lang/String;

    iput-object p2, p0, Li0/J;->e:Ljava/lang/Object;

    iput p3, p0, Li0/J;->f:I

    iput-object p4, p0, Li0/J;->g:Lc0/p;

    iput p5, p0, Li0/J;->h:F

    iput-object p6, p0, Li0/J;->i:Lc0/p;

    iput p7, p0, Li0/J;->j:F

    iput p8, p0, Li0/J;->k:F

    iput p9, p0, Li0/J;->l:I

    iput p10, p0, Li0/J;->m:I

    iput p11, p0, Li0/J;->n:F

    iput p12, p0, Li0/J;->o:F

    iput p13, p0, Li0/J;->p:F

    iput p14, p0, Li0/J;->q:F

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-class v3, Li0/J;

    if-eq v3, v2, :cond_1

    goto/16 :goto_0

    :cond_1
    check-cast p1, Li0/J;

    iget-object v2, p0, Li0/J;->d:Ljava/lang/String;

    iget-object v3, p1, Li0/J;->d:Ljava/lang/String;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    return v1

    :cond_2
    iget-object v2, p0, Li0/J;->g:Lc0/p;

    iget-object v3, p1, Li0/J;->g:Lc0/p;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    return v1

    :cond_3
    iget v2, p0, Li0/J;->h:F

    iget v3, p1, Li0/J;->h:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_8

    iget-object v2, p0, Li0/J;->i:Lc0/p;

    iget-object v3, p1, Li0/J;->i:Lc0/p;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    return v1

    :cond_4
    iget v2, p0, Li0/J;->j:F

    iget v3, p1, Li0/J;->j:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_8

    iget v2, p0, Li0/J;->k:F

    iget v3, p1, Li0/J;->k:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_8

    iget v2, p0, Li0/J;->l:I

    iget v3, p1, Li0/J;->l:I

    invoke-static {v2, v3}, Lc0/p;->r(II)Z

    move-result v2

    if-nez v2, :cond_5

    return v1

    :cond_5
    iget v2, p0, Li0/J;->m:I

    iget v3, p1, Li0/J;->m:I

    invoke-static {v2, v3}, Lc0/p;->s(II)Z

    move-result v2

    if-nez v2, :cond_6

    return v1

    :cond_6
    iget v2, p0, Li0/J;->n:F

    iget v3, p1, Li0/J;->n:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_8

    iget v2, p0, Li0/J;->o:F

    iget v3, p1, Li0/J;->o:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_8

    iget v2, p0, Li0/J;->p:F

    iget v3, p1, Li0/J;->p:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_8

    iget v2, p0, Li0/J;->q:F

    iget v3, p1, Li0/J;->q:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_8

    iget v2, p0, Li0/J;->f:I

    iget v3, p1, Li0/J;->f:I

    if-ne v2, v3, :cond_8

    iget-object v2, p0, Li0/J;->e:Ljava/lang/Object;

    iget-object p1, p1, Li0/J;->e:Ljava/lang/Object;

    invoke-static {v2, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    return v1

    :cond_7
    return v0

    :cond_8
    :goto_0
    return v1
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, Li0/J;->d:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Li0/J;->e:Ljava/lang/Object;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    const/4 v0, 0x0

    iget-object v3, p0, Li0/J;->g:Lc0/p;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v0

    :goto_0
    add-int/2addr v2, v3

    mul-int/2addr v2, v1

    iget v3, p0, Li0/J;->h:F

    invoke-static {v3, v2, v1}, Lm0/a;->a(FII)I

    move-result v2

    iget-object v3, p0, Li0/J;->i:Lc0/p;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :cond_1
    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget v0, p0, Li0/J;->j:F

    invoke-static {v0, v2, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget v2, p0, Li0/J;->k:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget v2, p0, Li0/J;->l:I

    invoke-static {v2, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget v2, p0, Li0/J;->m:I

    invoke-static {v2, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget v2, p0, Li0/J;->n:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget v2, p0, Li0/J;->o:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget v2, p0, Li0/J;->p:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget v2, p0, Li0/J;->q:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget v1, p0, Li0/J;->f:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method
