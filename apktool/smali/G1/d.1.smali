.class public final LG1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/H;


# static fields
.field public static final a:LG1/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LG1/d;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LG1/d;->a:LG1/d;

    return-void
.end method


# virtual methods
.method public final e(Ls0/J;Ljava/util/List;J)Ls0/I;
    .locals 1

    invoke-static {p3, p4}, LP0/a;->j(J)I

    move-result p2

    invoke-static {p3, p4}, LP0/a;->i(J)I

    move-result p3

    new-instance p4, LG1/c;

    const/4 v0, 0x0

    invoke-direct {p4, v0}, LG1/c;-><init>(I)V

    sget-object v0, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, p2, p3, v0, p4}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1
.end method
