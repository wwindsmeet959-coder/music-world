.class public abstract LV/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LV/f;

.field public static final b:LV/f;

.field public static final c:LV/e;

.field public static final d:LV/e;

.field public static final e:[Ljava/lang/StackTraceElement;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LV/f;

    const/high16 v1, -0x40800000    # -1.0f

    invoke-direct {v0, v1}, LV/f;-><init>(F)V

    sput-object v0, LV/a;->a:LV/f;

    new-instance v0, LV/f;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-direct {v0, v2}, LV/f;-><init>(F)V

    sput-object v0, LV/a;->b:LV/f;

    new-instance v0, LV/e;

    invoke-direct {v0, v1}, LV/e;-><init>(F)V

    sput-object v0, LV/a;->c:LV/e;

    new-instance v0, LV/e;

    invoke-direct {v0, v2}, LV/e;-><init>(F)V

    sput-object v0, LV/a;->d:LV/e;

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/StackTraceElement;

    sput-object v0, LV/a;->e:[Ljava/lang/StackTraceElement;

    return-void
.end method

.method public static final a(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final b(LV/q;LD2/f;)LV/q;
    .locals 1

    new-instance v0, LV/l;

    invoke-direct {v0, p1}, LV/l;-><init>(LD2/f;)V

    invoke-interface {p0, v0}, LV/q;->c(LV/q;)LV/q;

    move-result-object p0

    return-object p0
.end method

.method public static final c(LJ/p;LV/q;)LV/q;
    .locals 3

    sget-object v0, LV/m;->e:LV/m;

    invoke-interface {p1, v0}, LV/q;->b(LD2/c;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    const v0, 0x48ae8da7

    invoke-virtual {p0, v0}, LJ/p;->W(I)V

    sget-object v0, LV/n;->a:LV/n;

    new-instance v1, LD0/a;

    const/4 v2, 0x5

    invoke-direct {v1, v2, p0}, LD0/a;-><init>(ILjava/lang/Object;)V

    invoke-interface {p1, v0, v1}, LV/q;->a(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LV/q;

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LJ/p;->q(Z)V

    return-object p1
.end method

.method public static final d(LJ/p;LV/q;)LV/q;
    .locals 1

    const v0, 0x1a365f2c

    invoke-virtual {p0, v0}, LJ/p;->V(I)V

    invoke-static {p0, p1}, LV/a;->c(LJ/p;LV/q;)LV/q;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LJ/p;->q(Z)V

    return-object p1
.end method
