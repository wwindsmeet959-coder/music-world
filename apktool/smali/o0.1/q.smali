.class public abstract Lo0/q;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo0/a;

.field public static final b:Lo0/a;

.field public static final c:[Ljava/lang/StackTraceElement;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Lo0/a;

    const/16 v1, 0x3e8

    invoke-direct {v0, v1}, Lo0/a;-><init>(I)V

    sput-object v0, Lo0/q;->a:Lo0/a;

    new-instance v0, Lo0/a;

    const/16 v1, 0x3ef

    invoke-direct {v0, v1}, Lo0/a;-><init>(I)V

    new-instance v0, Lo0/a;

    const/16 v1, 0x3f0

    invoke-direct {v0, v1}, Lo0/a;-><init>(I)V

    new-instance v0, Lo0/a;

    const/16 v1, 0x3ea

    invoke-direct {v0, v1}, Lo0/a;-><init>(I)V

    sput-object v0, Lo0/q;->b:Lo0/a;

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/StackTraceElement;

    sput-object v0, Lo0/q;->c:[Ljava/lang/StackTraceElement;

    return-void
.end method

.method public static final a(Lo0/s;)Z
    .locals 1

    iget-boolean v0, p0, Lo0/s;->h:Z

    if-nez v0, :cond_0

    iget-boolean p0, p0, Lo0/s;->d:Z

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final b(Lo0/s;)Z
    .locals 1

    invoke-virtual {p0}, Lo0/s;->b()Z

    move-result v0

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lo0/s;->h:Z

    if-eqz v0, :cond_0

    iget-boolean p0, p0, Lo0/s;->d:Z

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final c(Lo0/s;)Z
    .locals 1

    iget-boolean v0, p0, Lo0/s;->h:Z

    if-eqz v0, :cond_0

    iget-boolean p0, p0, Lo0/s;->d:Z

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final d(II)Z
    .locals 0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final e(II)Z
    .locals 0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final f(Lo0/s;J)Z
    .locals 4

    iget-wide v0, p0, Lo0/s;->c:J

    invoke-static {v0, v1}, Lb0/c;->d(J)F

    move-result p0

    invoke-static {v0, v1}, Lb0/c;->e(J)F

    move-result v0

    const/16 v1, 0x20

    shr-long v1, p1, v1

    long-to-int v1, v1

    const-wide v2, 0xffffffffL

    and-long/2addr p1, v2

    long-to-int p1, p1

    const/4 p2, 0x0

    cmpg-float v2, p0, p2

    if-ltz v2, :cond_1

    int-to-float v1, v1

    cmpl-float p0, p0, v1

    if-gtz p0, :cond_1

    cmpg-float p0, v0, p2

    if-ltz p0, :cond_1

    int-to-float p0, p1

    cmpl-float p0, v0, p0

    if-lez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method public static final g(Lo0/s;JJ)Z
    .locals 7

    iget v0, p0, Lo0/s;->i:I

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lo0/q;->e(II)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0, p1, p2}, Lo0/q;->f(Lo0/s;J)Z

    move-result p0

    return p0

    :cond_0
    iget-wide v2, p0, Lo0/s;->c:J

    invoke-static {v2, v3}, Lb0/c;->d(J)F

    move-result p0

    invoke-static {v2, v3}, Lb0/c;->e(J)F

    move-result v0

    invoke-static {p3, p4}, Lb0/f;->e(J)F

    move-result v2

    neg-float v2, v2

    const/16 v3, 0x20

    shr-long v3, p1, v3

    long-to-int v3, v3

    int-to-float v3, v3

    invoke-static {p3, p4}, Lb0/f;->e(J)F

    move-result v4

    add-float/2addr v4, v3

    invoke-static {p3, p4}, Lb0/f;->b(J)F

    move-result v3

    neg-float v3, v3

    const-wide v5, 0xffffffffL

    and-long/2addr p1, v5

    long-to-int p1, p1

    int-to-float p1, p1

    invoke-static {p3, p4}, Lb0/f;->b(J)F

    move-result p2

    add-float/2addr p2, p1

    cmpg-float p1, p0, v2

    if-ltz p1, :cond_2

    cmpl-float p0, p0, v4

    if-gtz p0, :cond_2

    cmpg-float p0, v0, v3

    if-ltz p0, :cond_2

    cmpl-float p0, v0, p2

    if-lez p0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :cond_2
    :goto_0
    return v1
.end method

.method public static h(LV/q;Lo0/a;)LV/q;
    .locals 2

    new-instance v0, Landroidx/compose/ui/input/pointer/PointerHoverIconModifierElement;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Landroidx/compose/ui/input/pointer/PointerHoverIconModifierElement;-><init>(Lo0/a;Z)V

    invoke-interface {p0, v0}, LV/q;->c(LV/q;)LV/q;

    move-result-object p0

    return-object p0
.end method

.method public static final i(Lo0/s;Z)J
    .locals 4

    iget-wide v0, p0, Lo0/s;->g:J

    iget-wide v2, p0, Lo0/s;->c:J

    invoke-static {v2, v3, v0, v1}, Lb0/c;->g(JJ)J

    move-result-wide v0

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lo0/s;->b()Z

    move-result p0

    if-eqz p0, :cond_0

    const-wide/16 v0, 0x0

    :cond_0
    return-wide v0
.end method
