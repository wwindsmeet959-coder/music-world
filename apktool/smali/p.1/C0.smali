.class public final Lp/C0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr/o0;


# static fields
.field public static final i:LA/A;


# instance fields
.field public final a:LJ/g0;

.field public final b:LJ/g0;

.field public final c:Ls/i;

.field public final d:LJ/g0;

.field public e:F

.field public final f:Lr/q;

.field public final g:LJ/G;

.field public final h:LJ/G;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, Lp/A0;->e:Lp/A0;

    sget-object v1, Lp/r;->i:Lp/r;

    sget-object v2, LS/o;->a:LA/A;

    new-instance v2, LA/A;

    const/4 v3, 0x7

    invoke-direct {v2, v0, v1, v3}, LA/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    sput-object v2, Lp/C0;->i:LA/A;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, LJ/d;->M(I)LJ/g0;

    move-result-object p1

    iput-object p1, p0, Lp/C0;->a:LJ/g0;

    const/4 p1, 0x0

    invoke-static {p1}, LJ/d;->M(I)LJ/g0;

    move-result-object p1

    iput-object p1, p0, Lp/C0;->b:LJ/g0;

    new-instance p1, Ls/i;

    invoke-direct {p1}, Ls/i;-><init>()V

    iput-object p1, p0, Lp/C0;->c:Ls/i;

    const p1, 0x7fffffff

    invoke-static {p1}, LJ/d;->M(I)LJ/g0;

    move-result-object p1

    iput-object p1, p0, Lp/C0;->d:LJ/g0;

    new-instance p1, LA/J;

    const/16 v0, 0x17

    invoke-direct {p1, v0, p0}, LA/J;-><init>(ILjava/lang/Object;)V

    new-instance v0, Lr/q;

    invoke-direct {v0, p1}, Lr/q;-><init>(LD2/c;)V

    iput-object v0, p0, Lp/C0;->f:Lr/q;

    new-instance p1, Lp/B0;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, Lp/B0;-><init>(Lp/C0;I)V

    invoke-static {p1}, LJ/d;->F(LD2/a;)LJ/G;

    move-result-object p1

    iput-object p1, p0, Lp/C0;->g:LJ/G;

    new-instance p1, Lp/B0;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, Lp/B0;-><init>(Lp/C0;I)V

    invoke-static {p1}, LJ/d;->F(LD2/a;)LJ/G;

    move-result-object p1

    iput-object p1, p0, Lp/C0;->h:LJ/G;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, Lp/C0;->h:LJ/G;

    invoke-virtual {v0}, LJ/G;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final b(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lp/C0;->f:Lr/q;

    invoke-virtual {v0, p1, p2, p3}, Lr/q;->b(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, Lp/C0;->f:Lr/q;

    invoke-virtual {v0}, Lr/q;->c()Z

    move-result v0

    return v0
.end method

.method public final d()Z
    .locals 1

    iget-object v0, p0, Lp/C0;->g:LJ/G;

    invoke-virtual {v0}, LJ/G;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final e(F)F
    .locals 1

    iget-object v0, p0, Lp/C0;->f:Lr/q;

    invoke-virtual {v0, p1}, Lr/q;->e(F)F

    move-result p1

    return p1
.end method
