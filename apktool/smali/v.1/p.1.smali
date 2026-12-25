.class public final Lv/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt0/e;


# static fields
.field public static final f:Lv/n;


# instance fields
.field public final a:Lu/f;

.field public final b:Lo0/h;

.field public final c:Z

.field public final d:LP0/k;

.field public final e:Lr/T;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lv/n;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lv/p;->f:Lv/n;

    return-void
.end method

.method public constructor <init>(Lu/f;Lo0/h;ZLP0/k;Lr/T;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv/p;->a:Lu/f;

    iput-object p2, p0, Lv/p;->b:Lo0/h;

    iput-boolean p3, p0, Lv/p;->c:Z

    iput-object p4, p0, Lv/p;->d:LP0/k;

    iput-object p5, p0, Lv/p;->e:Lr/T;

    return-void
.end method


# virtual methods
.method public final f(Lv/m;I)Z
    .locals 4

    const/4 v0, 0x5

    invoke-static {p2, v0}, Ls0/W;->f(II)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x6

    invoke-static {p2, v0}, Ls0/W;->f(II)Z

    move-result v0

    :goto_0
    iget-object v2, p0, Lv/p;->e:Lr/T;

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    sget-object v0, Lr/T;->e:Lr/T;

    if-ne v2, v0, :cond_1

    :goto_1
    move v0, v1

    goto :goto_5

    :cond_1
    :goto_2
    move v0, v3

    goto :goto_5

    :cond_2
    const/4 v0, 0x3

    invoke-static {p2, v0}, Ls0/W;->f(II)Z

    move-result v0

    if-eqz v0, :cond_3

    move v0, v1

    goto :goto_3

    :cond_3
    const/4 v0, 0x4

    invoke-static {p2, v0}, Ls0/W;->f(II)Z

    move-result v0

    :goto_3
    if-eqz v0, :cond_4

    sget-object v0, Lr/T;->d:Lr/T;

    if-ne v2, v0, :cond_1

    goto :goto_1

    :cond_4
    invoke-static {p2, v1}, Ls0/W;->f(II)Z

    move-result v0

    if-eqz v0, :cond_5

    move v0, v1

    goto :goto_4

    :cond_5
    const/4 v0, 0x2

    invoke-static {p2, v0}, Ls0/W;->f(II)Z

    move-result v0

    :goto_4
    if-eqz v0, :cond_9

    goto :goto_2

    :goto_5
    if-eqz v0, :cond_6

    return v3

    :cond_6
    invoke-virtual {p0, p2}, Lv/p;->g(I)Z

    move-result p2

    if-eqz p2, :cond_8

    iget p1, p1, Lv/m;->b:I

    iget-object p2, p0, Lv/p;->a:Lu/f;

    iget-object p2, p2, Lu/f;->a:Lu/w;

    invoke-virtual {p2}, Lu/w;->g()Lu/o;

    move-result-object p2

    iget p2, p2, Lu/o;->m:I

    sub-int/2addr p2, v1

    if-ge p1, p2, :cond_7

    goto :goto_6

    :cond_7
    move v1, v3

    goto :goto_6

    :cond_8
    iget p1, p1, Lv/m;->a:I

    if-lez p1, :cond_7

    :goto_6
    return v1

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Lazy list does not support beyond bounds layout for the specified direction"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final g(I)Z
    .locals 5

    const/4 v0, 0x1

    invoke-static {p1, v0}, Ls0/W;->f(II)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    :cond_0
    move v0, v2

    goto :goto_1

    :cond_1
    const/4 v1, 0x2

    invoke-static {p1, v1}, Ls0/W;->f(II)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    const/4 v1, 0x5

    invoke-static {p1, v1}, Ls0/W;->f(II)Z

    move-result v1

    iget-boolean v3, p0, Lv/p;->c:Z

    if-eqz v1, :cond_4

    :cond_3
    :goto_0
    move v0, v3

    goto :goto_1

    :cond_4
    const/4 v1, 0x6

    invoke-static {p1, v1}, Ls0/W;->f(II)Z

    move-result v1

    if-eqz v1, :cond_5

    if-nez v3, :cond_0

    goto :goto_1

    :cond_5
    const/4 v1, 0x3

    invoke-static {p1, v1}, Ls0/W;->f(II)Z

    move-result v1

    iget-object v4, p0, Lv/p;->d:LP0/k;

    if-eqz v1, :cond_7

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p1, :cond_3

    if-ne p1, v0, :cond_6

    if-nez v3, :cond_0

    goto :goto_1

    :cond_6
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_7
    const/4 v1, 0x4

    invoke-static {p1, v1}, Ls0/W;->f(II)Z

    move-result p1

    if-eqz p1, :cond_a

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p1, :cond_9

    if-ne p1, v0, :cond_8

    goto :goto_0

    :cond_8
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_9
    if-nez v3, :cond_0

    :goto_1
    return v0

    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Lazy list does not support beyond bounds layout for the specified direction"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final getKey()Lt0/g;
    .locals 1

    sget-object v0, Ls0/f;->a:Lt0/g;

    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 0

    return-object p0
.end method
