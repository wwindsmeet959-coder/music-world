.class public final LZ1/D;
.super Ljava/util/AbstractMap;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final m:Ljava/lang/Object;


# instance fields
.field public transient d:Ljava/lang/Object;

.field public transient e:[I

.field public transient f:[Ljava/lang/Object;

.field public transient g:[Ljava/lang/Object;

.field public transient h:I

.field public transient i:I

.field public transient j:LZ1/A;

.field public transient k:LZ1/A;

.field public transient l:LZ1/C;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LZ1/D;->m:Ljava/lang/Object;

    return-void
.end method

.method public static a(I)LZ1/D;
    .locals 4

    new-instance v0, LZ1/D;

    invoke-direct {v0}, Ljava/util/AbstractMap;-><init>()V

    const/4 v1, 0x1

    if-ltz p0, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const-string v3, "Expected size must be >= 0"

    invoke-static {v3, v2}, Landroid/support/v4/media/session/b;->v(Ljava/lang/String;Z)V

    invoke-static {p0, v1}, LE1/b;->E(II)I

    move-result p0

    iput p0, v0, LZ1/D;->h:I

    return-object v0
.end method


# virtual methods
.method public final b()Ljava/util/Map;
    .locals 2

    iget-object v0, p0, LZ1/D;->d:Ljava/lang/Object;

    instance-of v1, v0, Ljava/util/Map;

    if-eqz v1, :cond_0

    check-cast v0, Ljava/util/Map;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final c()I
    .locals 2

    iget v0, p0, LZ1/D;->h:I

    and-int/lit8 v0, v0, 0x1f

    const/4 v1, 0x1

    shl-int v0, v1, v0

    sub-int/2addr v0, v1

    return v0
.end method

.method public final clear()V
    .locals 5

    invoke-virtual {p0}, LZ1/D;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget v0, p0, LZ1/D;->h:I

    add-int/lit8 v0, v0, 0x20

    iput v0, p0, LZ1/D;->h:I

    invoke-virtual {p0}, LZ1/D;->b()Ljava/util/Map;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LZ1/D;->size()I

    move-result v3

    const/4 v4, 0x3

    invoke-static {v3, v4}, LE1/b;->E(II)I

    move-result v3

    iput v3, p0, LZ1/D;->h:I

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    iput-object v2, p0, LZ1/D;->d:Ljava/lang/Object;

    iput v1, p0, LZ1/D;->i:I

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LZ1/D;->i()[Ljava/lang/Object;

    move-result-object v0

    iget v3, p0, LZ1/D;->i:I

    invoke-static {v0, v1, v3, v2}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    invoke-virtual {p0}, LZ1/D;->j()[Ljava/lang/Object;

    move-result-object v0

    iget v3, p0, LZ1/D;->i:I

    invoke-static {v0, v1, v3, v2}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    iget-object v0, p0, LZ1/D;->d:Ljava/lang/Object;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    instance-of v2, v0, [B

    if-eqz v2, :cond_2

    check-cast v0, [B

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([BB)V

    goto :goto_0

    :cond_2
    instance-of v2, v0, [S

    if-eqz v2, :cond_3

    check-cast v0, [S

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([SS)V

    goto :goto_0

    :cond_3
    check-cast v0, [I

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    :goto_0
    invoke-virtual {p0}, LZ1/D;->h()[I

    move-result-object v0

    iget v2, p0, LZ1/D;->i:I

    invoke-static {v0, v1, v2, v1}, Ljava/util/Arrays;->fill([IIII)V

    iput v1, p0, LZ1/D;->i:I

    :goto_1
    return-void
.end method

.method public final containsKey(Ljava/lang/Object;)Z
    .locals 1

    invoke-virtual {p0}, LZ1/D;->b()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, LZ1/D;->d(Ljava/lang/Object;)I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final containsValue(Ljava/lang/Object;)Z
    .locals 3

    invoke-virtual {p0}, LZ1/D;->b()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Ljava/util/Map;->containsValue(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget v2, p0, LZ1/D;->i:I

    if-ge v1, v2, :cond_2

    invoke-virtual {p0}, LZ1/D;->j()[Ljava/lang/Object;

    move-result-object v2

    aget-object v2, v2, v1

    invoke-static {p1, v2}, La/a;->f0(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return v0
.end method

.method public final d(Ljava/lang/Object;)I
    .locals 7

    invoke-virtual {p0}, LZ1/D;->f()Z

    move-result v0

    const/4 v1, -0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    invoke-static {p1}, LZ1/y;->q(Ljava/lang/Object;)I

    move-result v0

    invoke-virtual {p0}, LZ1/D;->c()I

    move-result v2

    iget-object v3, p0, LZ1/D;->d:Ljava/lang/Object;

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    and-int v4, v0, v2

    invoke-static {v4, v3}, LZ1/y;->r(ILjava/lang/Object;)I

    move-result v3

    if-nez v3, :cond_1

    return v1

    :cond_1
    not-int v4, v2

    and-int/2addr v0, v4

    :cond_2
    add-int/lit8 v3, v3, -0x1

    invoke-virtual {p0}, LZ1/D;->h()[I

    move-result-object v5

    aget v5, v5, v3

    and-int v6, v5, v4

    if-ne v6, v0, :cond_3

    invoke-virtual {p0}, LZ1/D;->i()[Ljava/lang/Object;

    move-result-object v6

    aget-object v6, v6, v3

    invoke-static {p1, v6}, La/a;->f0(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    return v3

    :cond_3
    and-int v3, v5, v2

    if-nez v3, :cond_2

    return v1
.end method

.method public final e(II)V
    .locals 10

    iget-object v0, p0, LZ1/D;->d:Ljava/lang/Object;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, LZ1/D;->h()[I

    move-result-object v1

    invoke-virtual {p0}, LZ1/D;->i()[Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p0}, LZ1/D;->j()[Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p0}, LZ1/D;->size()I

    move-result v4

    add-int/lit8 v5, v4, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    if-ge p1, v5, :cond_2

    aget-object v8, v2, v5

    aput-object v8, v2, p1

    aget-object v9, v3, v5

    aput-object v9, v3, p1

    aput-object v7, v2, v5

    aput-object v7, v3, v5

    aget v2, v1, v5

    aput v2, v1, p1

    aput v6, v1, v5

    invoke-static {v8}, LZ1/y;->q(Ljava/lang/Object;)I

    move-result v2

    and-int/2addr v2, p2

    invoke-static {v2, v0}, LZ1/y;->r(ILjava/lang/Object;)I

    move-result v3

    if-ne v3, v4, :cond_0

    add-int/lit8 p1, p1, 0x1

    invoke-static {v2, p1, v0}, LZ1/y;->s(IILjava/lang/Object;)V

    goto :goto_1

    :cond_0
    :goto_0
    add-int/lit8 v3, v3, -0x1

    aget v0, v1, v3

    and-int v2, v0, p2

    if-ne v2, v4, :cond_1

    add-int/lit8 p1, p1, 0x1

    invoke-static {v0, p1, p2}, LZ1/y;->k(III)I

    move-result p1

    aput p1, v1, v3

    goto :goto_1

    :cond_1
    move v3, v2

    goto :goto_0

    :cond_2
    aput-object v7, v2, p1

    aput-object v7, v3, p1

    aput v6, v1, p1

    :goto_1
    return-void
.end method

.method public final entrySet()Ljava/util/Set;
    .locals 2

    iget-object v0, p0, LZ1/D;->k:LZ1/A;

    if-nez v0, :cond_0

    new-instance v0, LZ1/A;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LZ1/A;-><init>(LZ1/D;I)V

    iput-object v0, p0, LZ1/D;->k:LZ1/A;

    :cond_0
    return-object v0
.end method

.method public final f()Z
    .locals 1

    iget-object v0, p0, LZ1/D;->d:Ljava/lang/Object;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    invoke-virtual {p0}, LZ1/D;->f()Z

    move-result v0

    sget-object v1, LZ1/D;->m:Ljava/lang/Object;

    if-eqz v0, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {p0}, LZ1/D;->c()I

    move-result v0

    iget-object v5, p0, LZ1/D;->d:Ljava/lang/Object;

    invoke-static {v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, LZ1/D;->h()[I

    move-result-object v6

    invoke-virtual {p0}, LZ1/D;->i()[Ljava/lang/Object;

    move-result-object v7

    const/4 v8, 0x0

    const/4 v3, 0x0

    move-object v2, p1

    move v4, v0

    invoke-static/range {v2 .. v8}, LZ1/y;->m(Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;[I[Ljava/lang/Object;[Ljava/lang/Object;)I

    move-result p1

    const/4 v2, -0x1

    if-ne p1, v2, :cond_1

    return-object v1

    :cond_1
    invoke-virtual {p0}, LZ1/D;->j()[Ljava/lang/Object;

    move-result-object v1

    aget-object v1, v1, p1

    invoke-virtual {p0, p1, v0}, LZ1/D;->e(II)V

    iget p1, p0, LZ1/D;->i:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, LZ1/D;->i:I

    iget p1, p0, LZ1/D;->h:I

    add-int/lit8 p1, p1, 0x20

    iput p1, p0, LZ1/D;->h:I

    return-object v1
.end method

.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LZ1/D;->b()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p0, p1}, LZ1/D;->d(Ljava/lang/Object;)I

    move-result p1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_1

    const/4 p1, 0x0

    return-object p1

    :cond_1
    invoke-virtual {p0}, LZ1/D;->j()[Ljava/lang/Object;

    move-result-object v0

    aget-object p1, v0, p1

    return-object p1
.end method

.method public final h()[I
    .locals 1

    iget-object v0, p0, LZ1/D;->e:[I

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, [I

    return-object v0
.end method

.method public final i()[Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LZ1/D;->f:[Ljava/lang/Object;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, [Ljava/lang/Object;

    return-object v0
.end method

.method public final isEmpty()Z
    .locals 1

    invoke-virtual {p0}, LZ1/D;->size()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final j()[Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LZ1/D;->g:[Ljava/lang/Object;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, [Ljava/lang/Object;

    return-object v0
.end method

.method public final k(IIII)I
    .locals 8

    invoke-static {p2}, LZ1/y;->d(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 p2, p2, -0x1

    if-eqz p4, :cond_0

    and-int/2addr p3, p2

    add-int/lit8 p4, p4, 0x1

    invoke-static {p3, p4, v0}, LZ1/y;->s(IILjava/lang/Object;)V

    :cond_0
    iget-object p3, p0, LZ1/D;->d:Ljava/lang/Object;

    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, LZ1/D;->h()[I

    move-result-object p4

    const/4 v1, 0x0

    :goto_0
    if-gt v1, p1, :cond_2

    invoke-static {v1, p3}, LZ1/y;->r(ILjava/lang/Object;)I

    move-result v2

    :goto_1
    if-eqz v2, :cond_1

    add-int/lit8 v3, v2, -0x1

    aget v4, p4, v3

    not-int v5, p1

    and-int/2addr v5, v4

    or-int/2addr v5, v1

    and-int v6, v5, p2

    invoke-static {v6, v0}, LZ1/y;->r(ILjava/lang/Object;)I

    move-result v7

    invoke-static {v6, v2, v0}, LZ1/y;->s(IILjava/lang/Object;)V

    invoke-static {v5, v7, p2}, LZ1/y;->k(III)I

    move-result v2

    aput v2, p4, v3

    and-int v2, v4, p1

    goto :goto_1

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    iput-object v0, p0, LZ1/D;->d:Ljava/lang/Object;

    invoke-static {p2}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result p1

    rsub-int/lit8 p1, p1, 0x20

    iget p3, p0, LZ1/D;->h:I

    const/16 p4, 0x1f

    invoke-static {p3, p1, p4}, LZ1/y;->k(III)I

    move-result p1

    iput p1, p0, LZ1/D;->h:I

    return p2
.end method

.method public final keySet()Ljava/util/Set;
    .locals 2

    iget-object v0, p0, LZ1/D;->j:LZ1/A;

    if-nez v0, :cond_0

    new-instance v0, LZ1/A;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LZ1/A;-><init>(LZ1/D;I)V

    iput-object v0, p0, LZ1/D;->j:LZ1/A;

    :cond_0
    return-object v0
.end method

.method public final put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    invoke-virtual/range {p0 .. p0}, LZ1/D;->f()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_0

    invoke-virtual/range {p0 .. p0}, LZ1/D;->f()Z

    move-result v3

    const-string v5, "Arrays already allocated"

    invoke-static {v5, v3}, Landroid/support/v4/media/session/b;->B(Ljava/lang/String;Z)V

    iget v3, v0, LZ1/D;->h:I

    invoke-static {v3}, LZ1/y;->t(I)I

    move-result v5

    invoke-static {v5}, LZ1/y;->d(I)Ljava/lang/Object;

    move-result-object v6

    iput-object v6, v0, LZ1/D;->d:Ljava/lang/Object;

    sub-int/2addr v5, v4

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    rsub-int/lit8 v5, v5, 0x20

    iget v6, v0, LZ1/D;->h:I

    const/16 v7, 0x1f

    invoke-static {v6, v5, v7}, LZ1/y;->k(III)I

    move-result v5

    iput v5, v0, LZ1/D;->h:I

    new-array v5, v3, [I

    iput-object v5, v0, LZ1/D;->e:[I

    new-array v5, v3, [Ljava/lang/Object;

    iput-object v5, v0, LZ1/D;->f:[Ljava/lang/Object;

    new-array v3, v3, [Ljava/lang/Object;

    iput-object v3, v0, LZ1/D;->g:[Ljava/lang/Object;

    :cond_0
    invoke-virtual/range {p0 .. p0}, LZ1/D;->b()Ljava/util/Map;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-interface {v3, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :cond_1
    invoke-virtual/range {p0 .. p0}, LZ1/D;->h()[I

    move-result-object v3

    invoke-virtual/range {p0 .. p0}, LZ1/D;->i()[Ljava/lang/Object;

    move-result-object v5

    invoke-virtual/range {p0 .. p0}, LZ1/D;->j()[Ljava/lang/Object;

    move-result-object v6

    iget v7, v0, LZ1/D;->i:I

    add-int/lit8 v8, v7, 0x1

    invoke-static/range {p1 .. p1}, LZ1/y;->q(Ljava/lang/Object;)I

    move-result v9

    invoke-virtual/range {p0 .. p0}, LZ1/D;->c()I

    move-result v10

    and-int v11, v9, v10

    iget-object v12, v0, LZ1/D;->d:Ljava/lang/Object;

    invoke-static {v12}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v11, v12}, LZ1/y;->r(ILjava/lang/Object;)I

    move-result v12

    if-nez v12, :cond_3

    if-le v8, v10, :cond_2

    invoke-static {v10}, LZ1/y;->l(I)I

    move-result v3

    invoke-virtual {v0, v10, v3, v9, v7}, LZ1/D;->k(IIII)I

    move-result v10

    goto/16 :goto_2

    :cond_2
    iget-object v3, v0, LZ1/D;->d:Ljava/lang/Object;

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v11, v8, v3}, LZ1/y;->s(IILjava/lang/Object;)V

    goto/16 :goto_2

    :cond_3
    not-int v11, v10

    and-int v15, v9, v11

    const/16 v16, 0x0

    :goto_0
    sub-int/2addr v12, v4

    aget v13, v3, v12

    and-int v14, v13, v11

    if-ne v14, v15, :cond_4

    aget-object v14, v5, v12

    invoke-static {v1, v14}, La/a;->f0(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_4

    aget-object v1, v6, v12

    aput-object v2, v6, v12

    return-object v1

    :cond_4
    and-int v14, v13, v10

    move-object/from16 v17, v5

    add-int/lit8 v5, v16, 0x1

    if-nez v14, :cond_b

    const/16 v6, 0x9

    if-lt v5, v6, :cond_8

    invoke-virtual/range {p0 .. p0}, LZ1/D;->c()I

    move-result v3

    add-int/2addr v3, v4

    new-instance v4, Ljava/util/LinkedHashMap;

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-direct {v4, v3, v5}, Ljava/util/LinkedHashMap;-><init>(IF)V

    invoke-virtual/range {p0 .. p0}, LZ1/D;->isEmpty()Z

    move-result v3

    const/4 v5, -0x1

    if-eqz v3, :cond_6

    :cond_5
    move v13, v5

    goto :goto_1

    :cond_6
    const/4 v13, 0x0

    :goto_1
    if-ltz v13, :cond_7

    invoke-virtual/range {p0 .. p0}, LZ1/D;->i()[Ljava/lang/Object;

    move-result-object v3

    aget-object v3, v3, v13

    invoke-virtual/range {p0 .. p0}, LZ1/D;->j()[Ljava/lang/Object;

    move-result-object v6

    aget-object v6, v6, v13

    invoke-interface {v4, v3, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v13, v13, 0x1

    iget v3, v0, LZ1/D;->i:I

    if-ge v13, v3, :cond_5

    goto :goto_1

    :cond_7
    iput-object v4, v0, LZ1/D;->d:Ljava/lang/Object;

    const/4 v3, 0x0

    iput-object v3, v0, LZ1/D;->e:[I

    iput-object v3, v0, LZ1/D;->f:[Ljava/lang/Object;

    iput-object v3, v0, LZ1/D;->g:[Ljava/lang/Object;

    iget v3, v0, LZ1/D;->h:I

    add-int/lit8 v3, v3, 0x20

    iput v3, v0, LZ1/D;->h:I

    invoke-interface {v4, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :cond_8
    if-le v8, v10, :cond_9

    invoke-static {v10}, LZ1/y;->l(I)I

    move-result v3

    invoke-virtual {v0, v10, v3, v9, v7}, LZ1/D;->k(IIII)I

    move-result v10

    goto :goto_2

    :cond_9
    invoke-static {v13, v8, v10}, LZ1/y;->k(III)I

    move-result v5

    aput v5, v3, v12

    :goto_2
    invoke-virtual/range {p0 .. p0}, LZ1/D;->h()[I

    move-result-object v3

    array-length v3, v3

    if-le v8, v3, :cond_a

    ushr-int/lit8 v5, v3, 0x1

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    add-int/2addr v5, v3

    or-int/2addr v4, v5

    const v5, 0x3fffffff    # 1.9999999f

    invoke-static {v5, v4}, Ljava/lang/Math;->min(II)I

    move-result v4

    if-eq v4, v3, :cond_a

    invoke-virtual/range {p0 .. p0}, LZ1/D;->h()[I

    move-result-object v3

    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v3

    iput-object v3, v0, LZ1/D;->e:[I

    invoke-virtual/range {p0 .. p0}, LZ1/D;->i()[Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v0, LZ1/D;->f:[Ljava/lang/Object;

    invoke-virtual/range {p0 .. p0}, LZ1/D;->j()[Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v0, LZ1/D;->g:[Ljava/lang/Object;

    :cond_a
    const/4 v12, 0x0

    invoke-static {v9, v12, v10}, LZ1/y;->k(III)I

    move-result v3

    invoke-virtual/range {p0 .. p0}, LZ1/D;->h()[I

    move-result-object v4

    aput v3, v4, v7

    invoke-virtual/range {p0 .. p0}, LZ1/D;->i()[Ljava/lang/Object;

    move-result-object v3

    aput-object v1, v3, v7

    invoke-virtual/range {p0 .. p0}, LZ1/D;->j()[Ljava/lang/Object;

    move-result-object v1

    aput-object v2, v1, v7

    iput v8, v0, LZ1/D;->i:I

    iget v1, v0, LZ1/D;->h:I

    add-int/lit8 v1, v1, 0x20

    iput v1, v0, LZ1/D;->h:I

    const/4 v13, 0x0

    return-object v13

    :cond_b
    move/from16 v16, v5

    move v12, v14

    move-object/from16 v5, v17

    goto/16 :goto_0
.end method

.method public final remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LZ1/D;->b()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p0, p1}, LZ1/D;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LZ1/D;->m:Ljava/lang/Object;

    if-ne p1, v0, :cond_1

    const/4 p1, 0x0

    :cond_1
    return-object p1
.end method

.method public final size()I
    .locals 1

    invoke-virtual {p0}, LZ1/D;->b()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0

    goto :goto_0

    :cond_0
    iget v0, p0, LZ1/D;->i:I

    :goto_0
    return v0
.end method

.method public final values()Ljava/util/Collection;
    .locals 1

    iget-object v0, p0, LZ1/D;->l:LZ1/C;

    if-nez v0, :cond_0

    new-instance v0, LZ1/C;

    invoke-direct {v0, p0}, LZ1/C;-><init>(LZ1/D;)V

    iput-object v0, p0, LZ1/D;->l:LZ1/C;

    :cond_0
    return-object v0
.end method
