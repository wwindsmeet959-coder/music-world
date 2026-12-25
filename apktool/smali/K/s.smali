.class public final LK/s;
.super LK/C;
.source "SourceFile"


# static fields
.field public static final c:LK/s;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LK/s;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-direct {v0, v1, v1, v2}, LK/C;-><init>(III)V

    sput-object v0, LK/s;->c:LK/s;

    return-void
.end method


# virtual methods
.method public final a(LC/o;LI0/h;LJ/H0;LJ/t;)V
    .locals 0

    invoke-static {p3, p4}, LJ/d;->S(LJ/H0;LJ/t;)V

    return-void
.end method
