.class public final LP1/p;
.super LP1/j;
.source "SourceFile"


# instance fields
.field public final a:Landroid/graphics/drawable/Drawable;

.field public final b:LP1/i;

.field public final c:LH1/f;

.field public final d:LN1/b;

.field public final e:Ljava/lang/String;

.field public final f:Z

.field public final g:Z


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;LP1/i;LH1/f;LN1/b;Ljava/lang/String;ZZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP1/p;->a:Landroid/graphics/drawable/Drawable;

    iput-object p2, p0, LP1/p;->b:LP1/i;

    iput-object p3, p0, LP1/p;->c:LH1/f;

    iput-object p4, p0, LP1/p;->d:LN1/b;

    iput-object p5, p0, LP1/p;->e:Ljava/lang/String;

    iput-boolean p6, p0, LP1/p;->f:Z

    iput-boolean p7, p0, LP1/p;->g:Z

    return-void
.end method


# virtual methods
.method public final a()LP1/i;
    .locals 1

    iget-object v0, p0, LP1/p;->b:LP1/i;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LP1/p;

    if-eqz v1, :cond_1

    check-cast p1, LP1/p;

    iget-object v1, p1, LP1/p;->a:Landroid/graphics/drawable/Drawable;

    iget-object v2, p0, LP1/p;->a:Landroid/graphics/drawable/Drawable;

    invoke-static {v2, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p1, LP1/p;->b:LP1/i;

    iget-object v2, p0, LP1/p;->b:LP1/i;

    invoke-static {v2, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LP1/p;->c:LH1/f;

    iget-object v2, p1, LP1/p;->c:LH1/f;

    if-ne v1, v2, :cond_1

    iget-object v1, p0, LP1/p;->d:LN1/b;

    iget-object v2, p1, LP1/p;->d:LN1/b;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LP1/p;->e:Ljava/lang/String;

    iget-object v2, p1, LP1/p;->e:Ljava/lang/String;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-boolean v1, p0, LP1/p;->f:Z

    iget-boolean v2, p1, LP1/p;->f:Z

    if-ne v1, v2, :cond_1

    iget-boolean v1, p0, LP1/p;->g:Z

    iget-boolean p1, p1, LP1/p;->g:Z

    if-ne v1, p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, LP1/p;->a:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LP1/p;->b:LP1/i;

    invoke-virtual {v2}, LP1/i;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LP1/p;->c:LH1/f;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    const/4 v2, 0x0

    iget-object v3, p0, LP1/p;->d:LN1/b;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, LN1/b;->hashCode()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v2

    :goto_0
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v3, p0, LP1/p;->e:Ljava/lang/String;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_1
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-boolean v2, p0, LP1/p;->f:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v1, p0, LP1/p;->g:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method
