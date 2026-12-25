.class public final synthetic LU2/u;
.super LE2/j;
.source "SourceFile"

# interfaces
.implements LD2/f;


# static fields
.field public static final l:LU2/u;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v6, LU2/u;

    const-string v4, "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"

    const/4 v5, 0x0

    const/4 v1, 0x3

    const-class v2, LT2/g;

    const-string v3, "emit"

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, LE2/j;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v6, LU2/u;->l:LU2/u;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LT2/g;

    check-cast p3, Lu2/d;

    invoke-interface {p1, p2, p3}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
