.class public final LK/l;
.super LK/C;
.source "SourceFile"


# static fields
.field public static final c:LK/l;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LK/l;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-direct {v0, v1, v1, v2}, LK/C;-><init>(III)V

    sput-object v0, LK/l;->c:LK/l;

    return-void
.end method


# virtual methods
.method public final a(LC/o;LI0/h;LJ/H0;LJ/t;)V
    .locals 0

    const/4 p1, 0x0

    invoke-virtual {p3, p1}, LJ/H0;->k(I)V

    return-void
.end method
