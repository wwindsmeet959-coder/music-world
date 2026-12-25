.class public abstract Ln/B;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo/S;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x7

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {v1, v1, v2, v0}, Lo/e;->l(FFLjava/lang/Object;I)Lo/S;

    move-result-object v0

    sput-object v0, Ln/B;->a:Lo/S;

    return-void
.end method

.method public static final a(JLo/m0;Ljava/lang/String;LJ/p;I)LJ/X0;
    .locals 9

    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_0

    sget-object p2, Ln/B;->a:Lo/S;

    :cond_0
    move-object v2, p2

    invoke-static {p0, p1}, Lc0/u;->g(J)Ld0/c;

    move-result-object p2

    invoke-virtual {p4, p2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p5

    if-nez p2, :cond_1

    sget-object p2, LJ/l;->a:LJ/W;

    if-ne p5, p2, :cond_2

    :cond_1
    invoke-static {p0, p1}, Lc0/u;->g(J)Ld0/c;

    move-result-object p2

    sget-object p5, Ln/g;->g:Ln/g;

    new-instance v0, LA/J;

    const/16 v1, 0x12

    invoke-direct {v0, v1, p2}, LA/J;-><init>(ILjava/lang/Object;)V

    sget-object p2, Lo/o0;->a:Lo/n0;

    new-instance p2, Lo/n0;

    invoke-direct {p2, p5, v0}, Lo/n0;-><init>(LD2/c;LD2/c;)V

    invoke-virtual {p4, p2}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object p5, p2

    :cond_2
    move-object v1, p5

    check-cast v1, Lo/n0;

    new-instance v0, Lc0/u;

    invoke-direct {v0, p0, p1}, Lc0/u;-><init>(J)V

    const/16 v8, 0x8

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/16 v7, 0x6000

    move-object v4, p3

    move-object v6, p4

    invoke-static/range {v0 .. v8}, Lo/h;->b(Ljava/lang/Object;Lo/n0;Lo/l;Ljava/lang/Float;Ljava/lang/String;LD2/c;LJ/p;II)LJ/X0;

    move-result-object p0

    return-object p0
.end method
