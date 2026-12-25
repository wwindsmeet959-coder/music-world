.class public final LC/t;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:LC/o;

.field public final synthetic f:I

.field public final synthetic g:I

.field public final synthetic h:LC/S;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LC/o;IILC/S;Lq2/f;)V
    .locals 0

    iput-object p1, p0, LC/t;->e:LC/o;

    iput p2, p0, LC/t;->f:I

    iput p3, p0, LC/t;->g:I

    iput-object p4, p0, LC/t;->h:LC/S;

    iput-object p5, p0, LC/t;->i:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 15

    const/4 v0, 0x1

    iget-object v1, p0, LC/t;->i:Ljava/lang/Object;

    invoke-interface {v1}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iget-object v2, p0, LC/t;->h:LC/S;

    invoke-virtual {v2}, LC/S;->c()I

    move-result v3

    const/4 v4, 0x0

    if-ne v3, v0, :cond_0

    move v3, v0

    goto :goto_0

    :cond_0
    move v3, v4

    :goto_0
    iget-object v5, p0, LC/t;->e:LC/o;

    iget-object v6, v5, LC/o;->e:Ljava/lang/Object;

    check-cast v6, LD0/G;

    iget v7, p0, LC/t;->f:I

    invoke-virtual {v6, v7}, LD0/G;->k(I)J

    move-result-wide v8

    sget v10, LD0/I;->c:I

    const/16 v10, 0x20

    shr-long v10, v8, v10

    long-to-int v10, v10

    invoke-virtual {v6, v10}, LD0/G;->e(I)I

    move-result v11

    iget-object v12, v6, LD0/G;->b:LD0/n;

    iget v12, v12, LD0/n;->f:I

    if-ne v11, v1, :cond_1

    goto :goto_1

    :cond_1
    if-lt v1, v12, :cond_2

    add-int/lit8 v10, v12, -0x1

    invoke-virtual {v6, v10}, LD0/G;->h(I)I

    move-result v10

    goto :goto_1

    :cond_2
    invoke-virtual {v6, v1}, LD0/G;->h(I)I

    move-result v10

    :goto_1
    const-wide v13, 0xffffffffL

    and-long/2addr v8, v13

    long-to-int v8, v8

    invoke-virtual {v6, v8}, LD0/G;->e(I)I

    move-result v9

    if-ne v9, v1, :cond_3

    goto :goto_2

    :cond_3
    if-lt v1, v12, :cond_4

    sub-int/2addr v12, v0

    invoke-virtual {v6, v12, v4}, LD0/G;->d(IZ)I

    move-result v8

    goto :goto_2

    :cond_4
    invoke-virtual {v6, v1, v4}, LD0/G;->d(IZ)I

    move-result v8

    :goto_2
    iget v0, p0, LC/t;->g:I

    if-ne v10, v0, :cond_5

    invoke-virtual {v5, v8}, LC/o;->a(I)LC/p;

    move-result-object v0

    goto :goto_4

    :cond_5
    if-ne v8, v0, :cond_6

    invoke-virtual {v5, v10}, LC/o;->a(I)LC/p;

    move-result-object v0

    goto :goto_4

    :cond_6
    iget-boolean v0, v2, LC/S;->b:Z

    xor-int/2addr v0, v3

    if-eqz v0, :cond_7

    if-gt v7, v8, :cond_8

    goto :goto_3

    :cond_7
    if-lt v7, v10, :cond_9

    :cond_8
    move v10, v8

    :cond_9
    :goto_3
    invoke-virtual {v5, v10}, LC/o;->a(I)LC/p;

    move-result-object v0

    :goto_4
    return-object v0
.end method
