.class public final Lp/X;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/H;


# static fields
.field public static final a:Lp/X;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lp/X;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lp/X;->a:Lp/X;

    return-void
.end method


# virtual methods
.method public final e(Ls0/J;Ljava/util/List;J)Ls0/I;
    .locals 1

    invoke-static {p3, p4}, LP0/a;->j(J)I

    move-result p2

    invoke-static {p3, p4}, LP0/a;->i(J)I

    move-result p3

    sget-object p4, Lp/r;->g:Lp/r;

    sget-object v0, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, p2, p3, v0, p4}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1
.end method
