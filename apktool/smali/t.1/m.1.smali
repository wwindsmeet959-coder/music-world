.class public final Lt/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/H;


# static fields
.field public static final b:Lt/m;

.field public static final c:Lt/m;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Lt/m;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lt/m;-><init>(I)V

    sput-object v0, Lt/m;->b:Lt/m;

    new-instance v0, Lt/m;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lt/m;-><init>(I)V

    sput-object v0, Lt/m;->c:Lt/m;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lt/m;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final e(Ls0/J;Ljava/util/List;J)Ls0/I;
    .locals 2

    iget p2, p0, Lt/m;->a:I

    packed-switch p2, :pswitch_data_0

    invoke-static {p3, p4}, LP0/a;->f(J)Z

    move-result p2

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    invoke-static {p3, p4}, LP0/a;->h(J)I

    move-result p2

    goto :goto_0

    :cond_0
    move p2, v0

    :goto_0
    invoke-static {p3, p4}, LP0/a;->e(J)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {p3, p4}, LP0/a;->g(J)I

    move-result v0

    :cond_1
    sget-object p3, Lt/l;->j:Lt/l;

    sget-object p4, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, p2, v0, p4, p3}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p3, p4}, LP0/a;->j(J)I

    move-result p2

    invoke-static {p3, p4}, LP0/a;->i(J)I

    move-result p3

    sget-object p4, Lt/l;->f:Lt/l;

    sget-object v0, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, p2, p3, v0, p4}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
